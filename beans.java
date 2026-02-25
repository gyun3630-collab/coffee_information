package org.techtown.project;

public class beans {
    String name;
    String country;
    String url;

    String momo;

    public beans(){
    }
    public beans(String name, String country, String url){
        this.name = name;
        this.country = country;
        this.url = url;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getUrl() {
        return url;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setMomo(String momo) {
        this.momo = momo;
    }

    public String getMomo() {
        return momo;
    }
}
