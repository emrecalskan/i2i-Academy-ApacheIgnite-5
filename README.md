<<<<<<< HEAD
﻿# Apache Ignite Subscriber Usage Simulation

Bu proje, Apache Ignite 3 uzerinde abone kullanim verilerinin saklanmasini ve guncellenmesini gosteren bir Java uygulamasidir.

## Kullanilan Teknolojiler

- Java 21
- Apache Maven
- Apache Ignite 3 Thin Client
- Docker
- Docker Compose

## Veri Modeli

Her abone icin asagidaki bilgiler tutulur:

- `customerId`: Abone kimligi ve primary key
- `dataUsage`: MB cinsinden internet kullanimi
- `smsUsage`: Gonderilen SMS sayisi
- `callUsage`: Dakika cinsinden konusma kullanimi

## Uygulamanin Isleyisi

1. Apache Ignite 3 node adresine Thin Client ile baglanir.
2. `Subscriber` tablosunu olusturur.
3. Onceki kayitlari temizler.
4. Baslangic degerleri sifir olan 5 abone ekler.
5. Abonelerin kullanim miktarlarini rastgele artirir.
6. Guncel kayitlari konsola yazdirir.

## Ignite Container

```powershell
docker compose up -d
```

Container durumunu kontrol etmek icin:

```powershell
docker compose ps
```

## Uygulamayi Calistirma

```powershell
mvn clean compile exec:java
```
=======
# i2i-Academy-ApacheIgnite-5
>>>>>>> fbc8efaf59edbe41db8cca4466e06fc8a501cfab
