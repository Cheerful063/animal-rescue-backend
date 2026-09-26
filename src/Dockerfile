FROM nginx:alpine
# 把animal-client（也就是dist）复制到nginx网页目录
COPY animal-client /usr/share/nginx/html
COPY nginx.conf /etc/nginx/conf.d/default.conf
EXPOSE 80
CMD ["nginx","-g","daemon off;"]
