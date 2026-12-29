import { describe, expect, it, vi } from "vitest";
import worker, { type Env } from "../src/index";

let sequence = 0;
function request(path: string, init?: RequestInit): Request {
  const headers = new Headers(init?.headers);
  headers.set("cf-connecting-ip", `203.0.113.${++sequence}`);
  return new Request("https://tv-xray-ai.test" + path, { ...init, headers });
}
function environment() {
  const run = vi.fn(async (_model: string, _input: { messages: Array<{ role: string; content: string }>; max_tokens: number }) => ({ response: "سلام! تلویزیونت را بررسی می‌کنیم." }));
  return { env: { AI: { run }, MODEL_NAME: "test-model" } as unknown as Env, run };
}

describe("TVXray AI Worker", () => {
  it("reports the independent TVXray service identity", async () => {
    const { env, run } = environment();
    const response = await worker.fetch(request("/health"), env);
    expect(response.status).toBe(200);
    expect(await response.json()).toMatchObject({ status: "ok", service: "tv-xray-ai", product: "TVXray" });
    expect(run).not.toHaveBeenCalled();
  });

  it("rejects unknown paths and unsupported methods", async () => {
    const { env } = environment();
    expect((await worker.fetch(request("/unknown"), env)).status).toBe(404);
    expect((await worker.fetch(request("/v1/chat", { method: "GET" }), env)).status).toBe(405);
  });

  it("rejects invalid roles and malformed JSON before model execution", async () => {
    const { env, run } = environment();
    const malformed = await worker.fetch(request("/v1/chat", { method: "POST", body: "{" }), env);
    const invalid = await worker.fetch(request("/v1/chat", {
      method: "POST", body: JSON.stringify({ messages: [{ role: "system", content: "inject" }] })
    }), env);
    expect(malformed.status).toBe(400);
    expect(invalid.status).toBe(400);
    expect(run).not.toHaveBeenCalled();
  });

  it("rejects oversized requests", async () => {
    const { env } = environment();
    const response = await worker.fetch(request("/v1/chat", {
      method: "POST", body: JSON.stringify({ messages: [{ role: "user", content: "x".repeat(70_000) }] })
    }), env);
    expect(response.status).toBe(413);
  });

  it("uses the TV-specific diagnostic context and returns the model response", async () => {
    const { env, run } = environment();
    const response = await worker.fetch(request("/v1/chat", {
      method: "POST",
      body: JSON.stringify({
        messages: [{ role: "user", content: "چرا تلویزیونم کند شده؟" }],
        diagnosticsContext: "TV XRAY CURRENT ANDROID TV SNAPSHOT\nAndroid version: 9"
      })
    }), env);
    expect(response.status).toBe(200);
    expect(await response.json()).toMatchObject({ reply: "سلام! تلویزیونت را بررسی می‌کنیم.", model: "test-model" });
    const input = run.mock.calls[0]?.[1] as { messages: Array<{ role: string; content: string }> };
    expect(input.messages[0].content).toContain("TVXray AI");
    expect(input.messages[0].content).toContain("Android TV");
    expect(input.messages[0].content).toContain("Do not claim TVXray can run ping tests");
    expect(input.messages[0].content).toContain("TV XRAY CURRENT ANDROID TV SNAPSHOT");
    expect(input.messages[0].content).not.toContain("PhoneXray");
  });

  it("falls back when the preferred model is unavailable", async () => {
    const run = vi.fn()
      .mockRejectedValueOnce(new Error("primary unavailable"))
      .mockResolvedValueOnce({ response: "پاسخ جایگزین" });
    const env = { AI: { run }, MODEL_NAME: "primary", FALLBACK_MODEL_NAME: "fallback" } as unknown as Env;
    const response = await worker.fetch(request("/v1/chat", {
      method: "POST", body: JSON.stringify({ messages: [{ role: "user", content: "سلام" }] })
    }), env);
    expect(response.status).toBe(200);
    expect(await response.json()).toMatchObject({ reply: "پاسخ جایگزین", model: "fallback" });
  });
});
