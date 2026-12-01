FROM node:20-alpine
WORKDIR /app
COPY android-mcp-bridge-source.tar.xz.b64 /tmp/source.tar.xz.b64
RUN base64 -d /tmp/source.tar.xz.b64 > /tmp/source.tar.xz \
    && tar -xJf /tmp/source.tar.xz --strip-components=2 -C /app android-mcp-bridge/server \
    && npm install --omit=dev --no-audit --no-fund \
    && rm -f /tmp/source.tar.xz /tmp/source.tar.xz.b64
ENV NODE_ENV=production
EXPOSE 10000
CMD ["npm", "start"]
