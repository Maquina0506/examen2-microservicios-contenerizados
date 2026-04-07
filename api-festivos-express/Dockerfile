FROM node:18-alpine
WORKDIR /usr/src/app

COPY package*.json ./
RUN npm ci --omit=dev

COPY src ./src
COPY mongo-init ./mongo-init

EXPOSE 3000
ENV PORT=3000
CMD ["npm", "start"]
