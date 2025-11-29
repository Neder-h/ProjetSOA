FROM node:18-alpine
WORKDIR /app
COPY services/student-service/package.json ./
COPY services/student-service/package-lock.json ./
RUN npm install --omit=dev
COPY services/student-service/ .
ENV PORT=3001
EXPOSE 3001
CMD ["npm", "start"]
