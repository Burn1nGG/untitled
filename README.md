# Banner Application

Простое Java Swing приложение с анимированным текстовым баннером.

## Сборка и запуск

### Локально:
```bash
javac src/*.java
java -cp src Main
```

### С Docker:

#### Простой Dockerfile:
```bash
docker build -f Dockerfile -t banner-app .
docker run --rm -e DISPLAY=:0 -v /tmp/.X11-unix:/tmp/.X11-unix banner-app
```

#### Multi-stage Dockerfile (оптимизирован):
```bash
docker build -f Dockerfile.multistage -t banner-app:optimized .
docker run --rm -e DISPLAY=:0 -v /tmp/.X11-unix:/tmp/.X11-unix banner-app:optimized
```

#### С Docker Compose:
```bash
docker-compose up
```

## Файлы:

- `Dockerfile` - простая версия для быстрого тестирования
- `Dockerfile.multistage` - оптимизированная версия с двумя стадиями сборки
- `docker-compose.yml` - конфигурация для запуска с Docker Compose
- `.dockerignore` - исключение ненужных файлов при сборке

## X11 Forwarding (Linux/Mac):

Для работы GUI приложения в Docker контейнере нужно X11 forwarding:

```bash
xhost +local:docker
docker run --rm -e DISPLAY=$DISPLAY -v /tmp/.X11-unix:/tmp/.X11-unix banner-app
```

## Примечание для Windows:

На Windows требуется X Server (Xming, VcXsrv или WSL2 с X11). Рекомендуется использовать WSL2:

```bash
docker run --rm -e DISPLAY=host.docker.internal:0 banner-app
```
