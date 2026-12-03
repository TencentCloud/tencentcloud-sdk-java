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

public class UserLogConfig extends AbstractModel {

    /**
    * 拉取模式
    */
    @SerializedName("PullMode")
    @Expose
    private String PullMode;

    /**
    * 跨账号拉取配置 【后端校验】 PullMode == `CROSS_ACCOUNT` 时必填
    */
    @SerializedName("CrossAccountConfig")
    @Expose
    private CrossAccountConfig CrossAccountConfig;

    /**
    * 跨账号拉取的 CLS 地域
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
     * Get 拉取模式 
     * @return PullMode 拉取模式
     */
    public String getPullMode() {
        return this.PullMode;
    }

    /**
     * Set 拉取模式
     * @param PullMode 拉取模式
     */
    public void setPullMode(String PullMode) {
        this.PullMode = PullMode;
    }

    /**
     * Get 跨账号拉取配置 【后端校验】 PullMode == `CROSS_ACCOUNT` 时必填 
     * @return CrossAccountConfig 跨账号拉取配置 【后端校验】 PullMode == `CROSS_ACCOUNT` 时必填
     */
    public CrossAccountConfig getCrossAccountConfig() {
        return this.CrossAccountConfig;
    }

    /**
     * Set 跨账号拉取配置 【后端校验】 PullMode == `CROSS_ACCOUNT` 时必填
     * @param CrossAccountConfig 跨账号拉取配置 【后端校验】 PullMode == `CROSS_ACCOUNT` 时必填
     */
    public void setCrossAccountConfig(CrossAccountConfig CrossAccountConfig) {
        this.CrossAccountConfig = CrossAccountConfig;
    }

    /**
     * Get 跨账号拉取的 CLS 地域 
     * @return Region 跨账号拉取的 CLS 地域
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set 跨账号拉取的 CLS 地域
     * @param Region 跨账号拉取的 CLS 地域
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    public UserLogConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UserLogConfig(UserLogConfig source) {
        if (source.PullMode != null) {
            this.PullMode = new String(source.PullMode);
        }
        if (source.CrossAccountConfig != null) {
            this.CrossAccountConfig = new CrossAccountConfig(source.CrossAccountConfig);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PullMode", this.PullMode);
        this.setParamObj(map, prefix + "CrossAccountConfig.", this.CrossAccountConfig);
        this.setParamSimple(map, prefix + "Region", this.Region);

    }
}

