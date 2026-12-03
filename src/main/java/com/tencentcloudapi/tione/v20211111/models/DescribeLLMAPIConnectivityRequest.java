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

public class DescribeLLMAPIConnectivityRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * <p>评测第三方url及鉴权信息</p>
    */
    @SerializedName("ThirdPartyAPIInfo")
    @Expose
    private ThirdPartyAPIInfo ThirdPartyAPIInfo;

    /**
    * <p>评测时所需推理参数</p>
    */
    @SerializedName("InferParam")
    @Expose
    private String InferParam;

    /**
    * <p>模型名称</p>
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * 配置管理模式的供应商 ID；与 ModelInfoId 同时填写，后端读取保存的鉴权信息
    */
    @SerializedName("SupplierId")
    @Expose
    private String SupplierId;

    /**
    * 配置管理模式的模型 ID；与 SupplierId 同时填写
    */
    @SerializedName("ModelInfoId")
    @Expose
    private String ModelInfoId;

    /**
     * Get <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p> 
     * @return TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     * @param TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    /**
     * Get <p>评测第三方url及鉴权信息</p> 
     * @return ThirdPartyAPIInfo <p>评测第三方url及鉴权信息</p>
     */
    public ThirdPartyAPIInfo getThirdPartyAPIInfo() {
        return this.ThirdPartyAPIInfo;
    }

    /**
     * Set <p>评测第三方url及鉴权信息</p>
     * @param ThirdPartyAPIInfo <p>评测第三方url及鉴权信息</p>
     */
    public void setThirdPartyAPIInfo(ThirdPartyAPIInfo ThirdPartyAPIInfo) {
        this.ThirdPartyAPIInfo = ThirdPartyAPIInfo;
    }

    /**
     * Get <p>评测时所需推理参数</p> 
     * @return InferParam <p>评测时所需推理参数</p>
     */
    public String getInferParam() {
        return this.InferParam;
    }

    /**
     * Set <p>评测时所需推理参数</p>
     * @param InferParam <p>评测时所需推理参数</p>
     */
    public void setInferParam(String InferParam) {
        this.InferParam = InferParam;
    }

    /**
     * Get <p>模型名称</p> 
     * @return ModelName <p>模型名称</p>
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set <p>模型名称</p>
     * @param ModelName <p>模型名称</p>
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get 配置管理模式的供应商 ID；与 ModelInfoId 同时填写，后端读取保存的鉴权信息 
     * @return SupplierId 配置管理模式的供应商 ID；与 ModelInfoId 同时填写，后端读取保存的鉴权信息
     */
    public String getSupplierId() {
        return this.SupplierId;
    }

    /**
     * Set 配置管理模式的供应商 ID；与 ModelInfoId 同时填写，后端读取保存的鉴权信息
     * @param SupplierId 配置管理模式的供应商 ID；与 ModelInfoId 同时填写，后端读取保存的鉴权信息
     */
    public void setSupplierId(String SupplierId) {
        this.SupplierId = SupplierId;
    }

    /**
     * Get 配置管理模式的模型 ID；与 SupplierId 同时填写 
     * @return ModelInfoId 配置管理模式的模型 ID；与 SupplierId 同时填写
     */
    public String getModelInfoId() {
        return this.ModelInfoId;
    }

    /**
     * Set 配置管理模式的模型 ID；与 SupplierId 同时填写
     * @param ModelInfoId 配置管理模式的模型 ID；与 SupplierId 同时填写
     */
    public void setModelInfoId(String ModelInfoId) {
        this.ModelInfoId = ModelInfoId;
    }

    public DescribeLLMAPIConnectivityRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeLLMAPIConnectivityRequest(DescribeLLMAPIConnectivityRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.ThirdPartyAPIInfo != null) {
            this.ThirdPartyAPIInfo = new ThirdPartyAPIInfo(source.ThirdPartyAPIInfo);
        }
        if (source.InferParam != null) {
            this.InferParam = new String(source.InferParam);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.SupplierId != null) {
            this.SupplierId = new String(source.SupplierId);
        }
        if (source.ModelInfoId != null) {
            this.ModelInfoId = new String(source.ModelInfoId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamObj(map, prefix + "ThirdPartyAPIInfo.", this.ThirdPartyAPIInfo);
        this.setParamSimple(map, prefix + "InferParam", this.InferParam);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "SupplierId", this.SupplierId);
        this.setParamSimple(map, prefix + "ModelInfoId", this.ModelInfoId);

    }
}

