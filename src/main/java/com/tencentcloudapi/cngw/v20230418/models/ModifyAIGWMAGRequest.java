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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyAIGWMAGRequest extends AbstractModel {

    /**
    * <p>网关实例id</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>MAG ID</p>
    */
    @SerializedName("MagId")
    @Expose
    private String MagId;

    /**
    * <p>MAG名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>模型名称列表</p>
    */
    @SerializedName("ModelNames")
    @Expose
    private String [] ModelNames;

    /**
    * <p>MAG描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>模型和供应商明细</p>
    */
    @SerializedName("AllowedModels")
    @Expose
    private AIGWAllowedModel [] AllowedModels;

    /**
     * Get <p>网关实例id</p> 
     * @return GatewayId <p>网关实例id</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>网关实例id</p>
     * @param GatewayId <p>网关实例id</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>MAG ID</p> 
     * @return MagId <p>MAG ID</p>
     */
    public String getMagId() {
        return this.MagId;
    }

    /**
     * Set <p>MAG ID</p>
     * @param MagId <p>MAG ID</p>
     */
    public void setMagId(String MagId) {
        this.MagId = MagId;
    }

    /**
     * Get <p>MAG名称</p> 
     * @return Name <p>MAG名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>MAG名称</p>
     * @param Name <p>MAG名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>模型名称列表</p> 
     * @return ModelNames <p>模型名称列表</p>
     */
    public String [] getModelNames() {
        return this.ModelNames;
    }

    /**
     * Set <p>模型名称列表</p>
     * @param ModelNames <p>模型名称列表</p>
     */
    public void setModelNames(String [] ModelNames) {
        this.ModelNames = ModelNames;
    }

    /**
     * Get <p>MAG描述</p> 
     * @return Description <p>MAG描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>MAG描述</p>
     * @param Description <p>MAG描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>模型和供应商明细</p> 
     * @return AllowedModels <p>模型和供应商明细</p>
     */
    public AIGWAllowedModel [] getAllowedModels() {
        return this.AllowedModels;
    }

    /**
     * Set <p>模型和供应商明细</p>
     * @param AllowedModels <p>模型和供应商明细</p>
     */
    public void setAllowedModels(AIGWAllowedModel [] AllowedModels) {
        this.AllowedModels = AllowedModels;
    }

    public ModifyAIGWMAGRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAIGWMAGRequest(ModifyAIGWMAGRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.MagId != null) {
            this.MagId = new String(source.MagId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ModelNames != null) {
            this.ModelNames = new String[source.ModelNames.length];
            for (int i = 0; i < source.ModelNames.length; i++) {
                this.ModelNames[i] = new String(source.ModelNames[i]);
            }
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.AllowedModels != null) {
            this.AllowedModels = new AIGWAllowedModel[source.AllowedModels.length];
            for (int i = 0; i < source.AllowedModels.length; i++) {
                this.AllowedModels[i] = new AIGWAllowedModel(source.AllowedModels[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "MagId", this.MagId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArraySimple(map, prefix + "ModelNames.", this.ModelNames);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArrayObj(map, prefix + "AllowedModels.", this.AllowedModels);

    }
}

