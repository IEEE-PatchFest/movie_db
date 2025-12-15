package com.example.movies_db.network

import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.OkHttpClient
import okhttp3.dnsoverhttps.DnsOverHttps
import java.net.InetAddress
import java.util.concurrent.TimeUnit

object DnsClient {

    fun getClient(): OkHttpClient {
        val bootstrap = OkHttpClient.Builder()
            .cache(null)
            .build()

        val dns = DnsOverHttps.Builder()
            .client(bootstrap)
            .url("https://dns.google/dns-query".toHttpUrl())
            .bootstrapDnsHosts(
                InetAddress.getByName("8.8.4.4"),
                InetAddress.getByName("8.8.8.8")
            )
            .build()

        return OkHttpClient.Builder()
            .dns(dns)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build()
    }
}