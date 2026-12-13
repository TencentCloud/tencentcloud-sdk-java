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
package com.tencentcloudapi.ssm.v20190923.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SecretAccount extends AbstractModel {

    /**
    * <p>凭据拥有者账号的主账号 UIN。</p>
    */
    @SerializedName("AccountUin")
    @Expose
    private String AccountUin;

    /**
    * <p>凭据拥有者账号的名称。</p><p>拥有者为请求者本人（单账号场景）时，没有名称数据来源，返回空字符串。</p>
    */
    @SerializedName("AccountName")
    @Expose
    private String AccountName;

    /**
    * <p>凭据拥有者账号的 AppID。</p>
    */
    @SerializedName("AccountAppID")
    @Expose
    private String AccountAppID;

    /**
     * Get <p>凭据拥有者账号的主账号 UIN。</p> 
     * @return AccountUin <p>凭据拥有者账号的主账号 UIN。</p>
     */
    public String getAccountUin() {
        return this.AccountUin;
    }

    /**
     * Set <p>凭据拥有者账号的主账号 UIN。</p>
     * @param AccountUin <p>凭据拥有者账号的主账号 UIN。</p>
     */
    public void setAccountUin(String AccountUin) {
        this.AccountUin = AccountUin;
    }

    /**
     * Get <p>凭据拥有者账号的名称。</p><p>拥有者为请求者本人（单账号场景）时，没有名称数据来源，返回空字符串。</p> 
     * @return AccountName <p>凭据拥有者账号的名称。</p><p>拥有者为请求者本人（单账号场景）时，没有名称数据来源，返回空字符串。</p>
     */
    public String getAccountName() {
        return this.AccountName;
    }

    /**
     * Set <p>凭据拥有者账号的名称。</p><p>拥有者为请求者本人（单账号场景）时，没有名称数据来源，返回空字符串。</p>
     * @param AccountName <p>凭据拥有者账号的名称。</p><p>拥有者为请求者本人（单账号场景）时，没有名称数据来源，返回空字符串。</p>
     */
    public void setAccountName(String AccountName) {
        this.AccountName = AccountName;
    }

    /**
     * Get <p>凭据拥有者账号的 AppID。</p> 
     * @return AccountAppID <p>凭据拥有者账号的 AppID。</p>
     */
    public String getAccountAppID() {
        return this.AccountAppID;
    }

    /**
     * Set <p>凭据拥有者账号的 AppID。</p>
     * @param AccountAppID <p>凭据拥有者账号的 AppID。</p>
     */
    public void setAccountAppID(String AccountAppID) {
        this.AccountAppID = AccountAppID;
    }

    public SecretAccount() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SecretAccount(SecretAccount source) {
        if (source.AccountUin != null) {
            this.AccountUin = new String(source.AccountUin);
        }
        if (source.AccountName != null) {
            this.AccountName = new String(source.AccountName);
        }
        if (source.AccountAppID != null) {
            this.AccountAppID = new String(source.AccountAppID);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AccountUin", this.AccountUin);
        this.setParamSimple(map, prefix + "AccountName", this.AccountName);
        this.setParamSimple(map, prefix + "AccountAppID", this.AccountAppID);

    }
}

