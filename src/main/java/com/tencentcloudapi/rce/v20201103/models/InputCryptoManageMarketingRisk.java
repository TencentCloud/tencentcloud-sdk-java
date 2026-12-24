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
package com.tencentcloudapi.rce.v20201103.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class InputCryptoManageMarketingRisk extends AbstractModel {

    /**
    * <p>是否授权：1已授权，否则未授权。 调用风险识别RCE接口服务时，客户需先明确授权。</p>
    */
    @SerializedName("IsAuthorized")
    @Expose
    private String IsAuthorized;

    /**
    * <p>加密类型：1AES加密</p>
    */
    @SerializedName("CryptoType")
    @Expose
    private String CryptoType;

    /**
    * <p>加密内容，非空时接口采用加密模式。</p>
    */
    @SerializedName("CryptoContent")
    @Expose
    private String CryptoContent;

    /**
     * Get <p>是否授权：1已授权，否则未授权。 调用风险识别RCE接口服务时，客户需先明确授权。</p> 
     * @return IsAuthorized <p>是否授权：1已授权，否则未授权。 调用风险识别RCE接口服务时，客户需先明确授权。</p>
     */
    public String getIsAuthorized() {
        return this.IsAuthorized;
    }

    /**
     * Set <p>是否授权：1已授权，否则未授权。 调用风险识别RCE接口服务时，客户需先明确授权。</p>
     * @param IsAuthorized <p>是否授权：1已授权，否则未授权。 调用风险识别RCE接口服务时，客户需先明确授权。</p>
     */
    public void setIsAuthorized(String IsAuthorized) {
        this.IsAuthorized = IsAuthorized;
    }

    /**
     * Get <p>加密类型：1AES加密</p> 
     * @return CryptoType <p>加密类型：1AES加密</p>
     */
    public String getCryptoType() {
        return this.CryptoType;
    }

    /**
     * Set <p>加密类型：1AES加密</p>
     * @param CryptoType <p>加密类型：1AES加密</p>
     */
    public void setCryptoType(String CryptoType) {
        this.CryptoType = CryptoType;
    }

    /**
     * Get <p>加密内容，非空时接口采用加密模式。</p> 
     * @return CryptoContent <p>加密内容，非空时接口采用加密模式。</p>
     */
    public String getCryptoContent() {
        return this.CryptoContent;
    }

    /**
     * Set <p>加密内容，非空时接口采用加密模式。</p>
     * @param CryptoContent <p>加密内容，非空时接口采用加密模式。</p>
     */
    public void setCryptoContent(String CryptoContent) {
        this.CryptoContent = CryptoContent;
    }

    public InputCryptoManageMarketingRisk() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InputCryptoManageMarketingRisk(InputCryptoManageMarketingRisk source) {
        if (source.IsAuthorized != null) {
            this.IsAuthorized = new String(source.IsAuthorized);
        }
        if (source.CryptoType != null) {
            this.CryptoType = new String(source.CryptoType);
        }
        if (source.CryptoContent != null) {
            this.CryptoContent = new String(source.CryptoContent);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "IsAuthorized", this.IsAuthorized);
        this.setParamSimple(map, prefix + "CryptoType", this.CryptoType);
        this.setParamSimple(map, prefix + "CryptoContent", this.CryptoContent);

    }
}

