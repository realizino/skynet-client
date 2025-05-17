package com.cyberdyne.skynet.skynetdesktop.Models;

public class Connectin_Models
{

    long id;
    String key;
    String protocol;
    String ip;
    String fn;
    int port;
    int thread_port;
    String connection_hash;

    public Connectin_Models() {
    }

    public Connectin_Models(long id, String key, String protocol, String ip, String fn, int port,int thread_port,String connection_hash) {
        this.id = id;
        this.key = key;
        this.protocol = protocol;
        this.ip = ip;
        this.fn = fn;
        this.port = port;
        this.connection_hash = connection_hash;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getProtocol() {
        return protocol;
    }

    public void setProtocol(String protocol) {
        this.protocol = protocol;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getFn() {
        return fn;
    }

    public void setFn(String fn) {
        this.fn = fn;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public String getConnection_hash() {
        return connection_hash;
    }

    public void setConnection_hash(String connection_hash) {
        this.connection_hash = connection_hash;
    }

    public int getThread_port() {
        return thread_port;
    }

    public void setThread_port(int thread_port) {
        this.thread_port = thread_port;
    }
}
