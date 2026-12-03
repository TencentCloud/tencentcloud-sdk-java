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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class EvaluationCOSCredential extends AbstractModel {

    /**
    * 临时SecretId
    */
    @SerializedName("TempSecretId")
    @Expose
    private String TempSecretId;

    /**
    * 临时SecretKey
    */
    @SerializedName("TempSecretKey")
    @Expose
    private String TempSecretKey;

    /**
    * 临时token
    */
    @SerializedName("Token")
    @Expose
    private String Token;

    /**
    * 有效期时长
    */
    @SerializedName("ExpiredTime")
    @Expose
    private Long ExpiredTime;

    /**
    * 有效期开始时间
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * 过期时间
    */
    @SerializedName("Expiration")
    @Expose
    private String Expiration;

    /**
     * Get 临时SecretId 
     * @return TempSecretId 临时SecretId
     */
    public String getTempSecretId() {
        return this.TempSecretId;
    }

    /**
     * Set 临时SecretId
     * @param TempSecretId 临时SecretId
     */
    public void setTempSecretId(String TempSecretId) {
        this.TempSecretId = TempSecretId;
    }

    /**
     * Get 临时SecretKey 
     * @return TempSecretKey 临时SecretKey
     */
    public String getTempSecretKey() {
        return this.TempSecretKey;
    }

    /**
     * Set 临时SecretKey
     * @param TempSecretKey 临时SecretKey
     */
    public void setTempSecretKey(String TempSecretKey) {
        this.TempSecretKey = TempSecretKey;
    }

    /**
     * Get 临时token 
     * @return Token 临时token
     */
    public String getToken() {
        return this.Token;
    }

    /**
     * Set 临时token
     * @param Token 临时token
     */
    public void setToken(String Token) {
        this.Token = Token;
    }

    /**
     * Get 有效期时长 
     * @return ExpiredTime 有效期时长
     */
    public Long getExpiredTime() {
        return this.ExpiredTime;
    }

    /**
     * Set 有效期时长
     * @param ExpiredTime 有效期时长
     */
    public void setExpiredTime(Long ExpiredTime) {
        this.ExpiredTime = ExpiredTime;
    }

    /**
     * Get 有效期开始时间 
     * @return StartTime 有效期开始时间
     */
    public Long getStartTime() {
        return this.StartTime;
    }

    /**
     * Set 有效期开始时间
     * @param StartTime 有效期开始时间
     */
    public void setStartTime(Long StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get 过期时间 
     * @return Expiration 过期时间
     */
    public String getExpiration() {
        return this.Expiration;
    }

    /**
     * Set 过期时间
     * @param Expiration 过期时间
     */
    public void setExpiration(String Expiration) {
        this.Expiration = Expiration;
    }

    public EvaluationCOSCredential() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationCOSCredential(EvaluationCOSCredential source) {
        if (source.TempSecretId != null) {
            this.TempSecretId = new String(source.TempSecretId);
        }
        if (source.TempSecretKey != null) {
            this.TempSecretKey = new String(source.TempSecretKey);
        }
        if (source.Token != null) {
            this.Token = new String(source.Token);
        }
        if (source.ExpiredTime != null) {
            this.ExpiredTime = new Long(source.ExpiredTime);
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.Expiration != null) {
            this.Expiration = new String(source.Expiration);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TempSecretId", this.TempSecretId);
        this.setParamSimple(map, prefix + "TempSecretKey", this.TempSecretKey);
        this.setParamSimple(map, prefix + "Token", this.Token);
        this.setParamSimple(map, prefix + "ExpiredTime", this.ExpiredTime);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "Expiration", this.Expiration);

    }
}

