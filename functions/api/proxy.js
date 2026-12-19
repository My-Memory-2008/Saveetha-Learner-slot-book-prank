export async function onRequest(context) {
  const { request } = context;

  // 1. Get the target Saveetha URL from the '?url=' parameter
  const url = new URL(request.url);
  const targetUrl = url.searchParams.get("url");

  if (!targetUrl || !targetUrl.startsWith("https://saveetha.com")) {
    return new Response(JSON.stringify({ error: "Invalid or missing target URL" }), {
      status: 400,
      headers: { "Content-Type": "application/json" },
    });
  }

  // 2. Clean headers and forward the request to Saveetha
  const forwardHeaders = new Headers(request.headers);
  forwardHeaders.delete("Host");
  forwardHeaders.set("Origin", "https://saveetha.com");
  forwardHeaders.set("Referer", "https://saveetha.com");

  const response = await fetch(targetUrl, {
    method: request.method,
    headers: forwardHeaders,
    body: request.method !== "GET" && request.method !== "HEAD" ? await request.text() : undefined,
  });

  // 3. Return Saveetha's response directly to your frontend
  return new Response(response.body, {
    status: response.status,
    statusText: response.statusText,
    headers: response.headers,
  });
}
