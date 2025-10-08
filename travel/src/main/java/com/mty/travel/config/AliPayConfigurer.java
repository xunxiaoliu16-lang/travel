package com.mty.travel.config;

import com.alipay.easysdk.factory.Factory;
import com.alipay.easysdk.kernel.Config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AliPayConfigurer {

    @Bean
    public void setOptions() {
        Factory.setOptions(getOptions());
    }

    private Config getOptions() {
        Config config = new Config();
        config.protocol = "https";
        config.gatewayHost = "openapi-sandbox.dl.alipaydev.com";
        config.signType = "RSA2";

        /** <-- 请填写您的AppId，例如：2019091767145019 --> */
        config.appId = "9021000135619140";

        // 为避免私钥随源码泄露，推荐从文件中读取私钥字符串而不是写入源码中
        /**"<-- 请填写您的应用私钥，例如：MIIEvQIBADANB ... ... -->**/
        config.merchantPrivateKey = "MIIEvwIBADANBgkqhkiG9w0BAQEFAASCBKkwggSlAgEAAoIBAQCOHZWnuSJ6N4F051sUZbZTvKYaxIoEZBMu6gX4IVXNhkb1liywlgPVz61YHhM2IpCaDzJTTPjm5uQwqW3MpVZHxC3Xyt6mMlQ3+7cdPUo/+YmZZHzUK6q0Tjt3w4tGP70AfxWMO/K9CKk72UEGhI1aWvz583U+8le/Ft6Vo87jtTaNQV17EajKVsN2DpPN4ca7701mYEvP+bDJaQUNg5HeHvb3sJQmEl/HLtIQnmrfbgogh6ClcXVHPTaeljYxY8Y4QkDHAovSetEM3FnpNj5T78S9e9sUzm3ycz3aiupeQZXdlrKqPfHxT8C8lWHJgmr9QQoW2+JEib8i/b06ZXInAgMBAAECggEBAIFPigzC+Awc1T56BPXaVrx6uulATBUSuiHF7wiHzHrl40szChbjaTnzbdbwBqsLaGfFzBTfxNrU3G0qvS2og4lpiA0CGvU+dkM6VrPUQOtVM07PkIW99eV6CcI/u0qAVIlPGVwwb/5xEwvR8sjrc3Lzt5v3WoecGxtUw9OE6YtmyT9H1Iov4Iw/O3m3QoBViKrhdctZ77aoxRsfvv8ALgfnsWHYOfhVAJeWCS7MKlS8tir3R+9PLPLYLuCfJ2kcxZ3JmwZWUKIqtgdUYw9u61Yj07hK2u2Hp0w7oiPzOKz6OkZtc2PeijeFmPzw+99t0OR1I32p10L3laWWVpo8jAECgYEA3Bl+zGvR00FXI0lCVvOecB5eJGkpzhJcnF0EB+ByBEV9kWmmZBdYWRoDTTH8LEzbMlNbIwjLQ0db3AojQfMjUvHpjXSiNMtbU932zyftYMC5x6+thbzetSVoBF10rcadTC/DWuFDtwsLDQJjXCsxEdb1T9jKInjE04H2wsvwGeECgYEApUvHbVVKxzIti3YlEUWWexZG59FkHwR2kGNxuLMVEaYAAkKCrzJPuj3MYgYs0UlA2fdthpTs9cBj/a0MOymPCOaHtsGlIqa0gbU0oDzqGT4/Wz3kx89xPyNNpx3LLNypIi49Jh41/y8CfBRFbDyIgNdqiMZtJtdzfPwf7acuXQcCgYEAkSq7p+ZhMR3CdEKIX8M0t6w/2XIHIaSYsoTi+LL/YHPY2wS8uv1uxu3SSaLzOODEHhA+ZwAQ2GIDY0DIemH75WQq76KCraGGre0TMRSbixnyLpNfNnsYxI9UaLSfFVKPQsWp6pHy0JKXClCN6ieOqL6Hc89/mnbfEsWAVICf7uECgYAGWSu2mkD994JiSc5QpICMB6X/fz4+Jri7AOa8NjyH6f00GQPV4LPJLlhsJ1qPSyXveR4+vfd/1LzCYGQI3aa9q8TokvVZqFdkZ+Y2hUBkacybH3xq5B+wUhXIZk+IUI06X9Y/YYenXlHVHB4ycvy3Hg7cY+qLRFkOIszDHtmb/wKBgQDDrscQYXGXSxsO9JnZaTYM9T6N2wipneNzPRAza5V2gc3B1ekj4ddXt2m3wYEP0+WgZUQFX1UsOHAZH7mLhz+SIeY7Kjo9N75AaQUD6rrYIESS7M1AWN5ypJEhg5bEI4F4oJqF4bwjn2FGV/qgpCSw4niidJztm4F0BjPuKupTPQ==";

        //注：证书文件路径支持设置为文件系统中的路径或CLASS_PATH中的路径，优先从文件系统中加载，加载失败后会继续尝试从CLASS_PATH中加载
        //config.merchantCertPath = "<-- 请填写您的应用公钥证书文件路径，例如：/foo/appCertPublicKey_2019051064521003.crt -->";
        //config.alipayCertPath = "<-- 请填写您的支付宝公钥证书文件路径，例如：/foo/alipayCertPublicKey_RSA2.crt -->";
        //config.alipayRootCertPath = "<-- 请填写您的支付宝根证书文件路径，例如：/foo/alipayRootCert.crt -->";

        //注：如果采用非证书模式，则无需赋值上面的三个证书路径，改为赋值如下的支付宝公钥字符串即可
        /** <-- 请填写您的支付宝公钥，例如：MIIBIjANBg... --> */
        config.alipayPublicKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAlaVNVlI/CkeZEBPh1fTMv+2PTeO5yqGnm8SVsHv5J5vkRrvgyZnuN7GKTNE9Kab32To7SGwkee2bmi5cViR1X9ksZdxwqPe0FveO4lGyHY/PbNMtJI8PkDYI+ZqFAR20+ckPAgaOAt/pWnkc+opHjL5c0Sfpzc/8RO8+7iRrLwTlM5Krt1AThAtceMQv7KB8UDX0lgA+E73969k4k7A6o41p53L2xtSm6C7VmkgPaKV0RVfHRGj9IKlRsV2ycL9mcXyPMhJC/sWvPjrnhAwtAoiZf87kfvk9DAFZK64mGWfmvU9Cv+kEUeNxn56lRTnUa/NXt2wTJUheoyrwq7mHnwIDAQAB";

        //可设置异步通知接收服务地址（可选）
        //config.notifyUrl = "<-- 请填写您的支付类接口异步通知接收服务地址，例如：https://www.test.com/callback -->";

        return config;
    }
}
