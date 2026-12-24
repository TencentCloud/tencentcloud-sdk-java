/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class VipConfigItem extends AbstractModel {

    /**
    * CKafka 接入地址，格式为域名或 IP 加端口，例如 kafka.example.com:9092
    */
    @SerializedName("Vip")
    @Expose
    private String Vip;

    /**
    * 是否需要密码认证
枚举值：
0：不需要密码
1：需要密码
    */
    @SerializedName("HasPwd")
    @Expose
    private Long HasPwd;

    /**
    * 是否启用 SSL
枚举值：
0：未启用
1：已启用
    */
    @SerializedName("EnableSSL")
    @Expose
    private Long EnableSSL;

    /**
     * Get CKafka 接入地址，格式为域名或 IP 加端口，例如 kafka.example.com:9092 
     * @return Vip CKafka 接入地址，格式为域名或 IP 加端口，例如 kafka.example.com:9092
     */
    public String getVip() {
        return this.Vip;
    }

    /**
     * Set CKafka 接入地址，格式为域名或 IP 加端口，例如 kafka.example.com:9092
     * @param Vip CKafka 接入地址，格式为域名或 IP 加端口，例如 kafka.example.com:9092
     */
    public void setVip(String Vip) {
        this.Vip = Vip;
    }

    /**
     * Get 是否需要密码认证
枚举值：
0：不需要密码
1：需要密码 
     * @return HasPwd 是否需要密码认证
枚举值：
0：不需要密码
1：需要密码
     */
    public Long getHasPwd() {
        return this.HasPwd;
    }

    /**
     * Set 是否需要密码认证
枚举值：
0：不需要密码
1：需要密码
     * @param HasPwd 是否需要密码认证
枚举值：
0：不需要密码
1：需要密码
     */
    public void setHasPwd(Long HasPwd) {
        this.HasPwd = HasPwd;
    }

    /**
     * Get 是否启用 SSL
枚举值：
0：未启用
1：已启用 
     * @return EnableSSL 是否启用 SSL
枚举值：
0：未启用
1：已启用
     */
    public Long getEnableSSL() {
        return this.EnableSSL;
    }

    /**
     * Set 是否启用 SSL
枚举值：
0：未启用
1：已启用
     * @param EnableSSL 是否启用 SSL
枚举值：
0：未启用
1：已启用
     */
    public void setEnableSSL(Long EnableSSL) {
        this.EnableSSL = EnableSSL;
    }

    public VipConfigItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public VipConfigItem(VipConfigItem source) {
        if (source.Vip != null) {
            this.Vip = new String(source.Vip);
        }
        if (source.HasPwd != null) {
            this.HasPwd = new Long(source.HasPwd);
        }
        if (source.EnableSSL != null) {
            this.EnableSSL = new Long(source.EnableSSL);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Vip", this.Vip);
        this.setParamSimple(map, prefix + "HasPwd", this.HasPwd);
        this.setParamSimple(map, prefix + "EnableSSL", this.EnableSSL);

    }
}

