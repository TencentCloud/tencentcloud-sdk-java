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
package com.tencentcloudapi.es.v20180416.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpdateServerlessDiRequest extends AbstractModel {

    /**
    * 数据接入id
    */
    @SerializedName("DiId")
    @Expose
    private String DiId;

    /**
    * 变更cvm数据源配置
    */
    @SerializedName("DiSourceCvm")
    @Expose
    private DiSourceCvm DiSourceCvm;

    /**
    * 变更tke数据源配置
    */
    @SerializedName("DiSourceTke")
    @Expose
    private DiSourceTke DiSourceTke;

    /**
    * 目的端serverless
    */
    @SerializedName("DiSinkServerless")
    @Expose
    private DiSinkServerless DiSinkServerless;

    /**
    * 目的端serverless索引id
    */
    @SerializedName("ServerlessId")
    @Expose
    private String ServerlessId;

    /**
     * Get 数据接入id 
     * @return DiId 数据接入id
     */
    public String getDiId() {
        return this.DiId;
    }

    /**
     * Set 数据接入id
     * @param DiId 数据接入id
     */
    public void setDiId(String DiId) {
        this.DiId = DiId;
    }

    /**
     * Get 变更cvm数据源配置 
     * @return DiSourceCvm 变更cvm数据源配置
     */
    public DiSourceCvm getDiSourceCvm() {
        return this.DiSourceCvm;
    }

    /**
     * Set 变更cvm数据源配置
     * @param DiSourceCvm 变更cvm数据源配置
     */
    public void setDiSourceCvm(DiSourceCvm DiSourceCvm) {
        this.DiSourceCvm = DiSourceCvm;
    }

    /**
     * Get 变更tke数据源配置 
     * @return DiSourceTke 变更tke数据源配置
     */
    public DiSourceTke getDiSourceTke() {
        return this.DiSourceTke;
    }

    /**
     * Set 变更tke数据源配置
     * @param DiSourceTke 变更tke数据源配置
     */
    public void setDiSourceTke(DiSourceTke DiSourceTke) {
        this.DiSourceTke = DiSourceTke;
    }

    /**
     * Get 目的端serverless 
     * @return DiSinkServerless 目的端serverless
     */
    public DiSinkServerless getDiSinkServerless() {
        return this.DiSinkServerless;
    }

    /**
     * Set 目的端serverless
     * @param DiSinkServerless 目的端serverless
     */
    public void setDiSinkServerless(DiSinkServerless DiSinkServerless) {
        this.DiSinkServerless = DiSinkServerless;
    }

    /**
     * Get 目的端serverless索引id 
     * @return ServerlessId 目的端serverless索引id
     */
    public String getServerlessId() {
        return this.ServerlessId;
    }

    /**
     * Set 目的端serverless索引id
     * @param ServerlessId 目的端serverless索引id
     */
    public void setServerlessId(String ServerlessId) {
        this.ServerlessId = ServerlessId;
    }

    public UpdateServerlessDiRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateServerlessDiRequest(UpdateServerlessDiRequest source) {
        if (source.DiId != null) {
            this.DiId = new String(source.DiId);
        }
        if (source.DiSourceCvm != null) {
            this.DiSourceCvm = new DiSourceCvm(source.DiSourceCvm);
        }
        if (source.DiSourceTke != null) {
            this.DiSourceTke = new DiSourceTke(source.DiSourceTke);
        }
        if (source.DiSinkServerless != null) {
            this.DiSinkServerless = new DiSinkServerless(source.DiSinkServerless);
        }
        if (source.ServerlessId != null) {
            this.ServerlessId = new String(source.ServerlessId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DiId", this.DiId);
        this.setParamObj(map, prefix + "DiSourceCvm.", this.DiSourceCvm);
        this.setParamObj(map, prefix + "DiSourceTke.", this.DiSourceTke);
        this.setParamObj(map, prefix + "DiSinkServerless.", this.DiSinkServerless);
        this.setParamSimple(map, prefix + "ServerlessId", this.ServerlessId);

    }
}

