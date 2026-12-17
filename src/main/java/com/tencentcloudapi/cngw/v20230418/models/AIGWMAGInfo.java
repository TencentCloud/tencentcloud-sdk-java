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

public class AIGWMAGInfo extends AbstractModel {

    /**
    * <p>MAG ID</p>
    */
    @SerializedName("MagId")
    @Expose
    private String MagId;

    /**
    * <p>MAG名字</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>MAG描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>模型列表</p>
    */
    @SerializedName("ModelNames")
    @Expose
    private String [] ModelNames;

    /**
    * <p>包含的模型数量</p>
    */
    @SerializedName("ModelCount")
    @Expose
    private Long ModelCount;

    /**
    * <p>被引用的授权记录数</p>
    */
    @SerializedName("ReferencedByCount")
    @Expose
    private Long ReferencedByCount;

    /**
    * <p>创建时间</p>
    */
    @SerializedName("CreatedAt")
    @Expose
    private String CreatedAt;

    /**
    * <p>修改时间</p>
    */
    @SerializedName("UpdatedAt")
    @Expose
    private String UpdatedAt;

    /**
    * <p>模型 + 供应商明细</p>
    */
    @SerializedName("AllowedModels")
    @Expose
    private AIGWAllowedModel [] AllowedModels;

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
     * Get <p>MAG名字</p> 
     * @return Name <p>MAG名字</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>MAG名字</p>
     * @param Name <p>MAG名字</p>
     */
    public void setName(String Name) {
        this.Name = Name;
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
     * Get <p>模型列表</p> 
     * @return ModelNames <p>模型列表</p>
     */
    public String [] getModelNames() {
        return this.ModelNames;
    }

    /**
     * Set <p>模型列表</p>
     * @param ModelNames <p>模型列表</p>
     */
    public void setModelNames(String [] ModelNames) {
        this.ModelNames = ModelNames;
    }

    /**
     * Get <p>包含的模型数量</p> 
     * @return ModelCount <p>包含的模型数量</p>
     */
    public Long getModelCount() {
        return this.ModelCount;
    }

    /**
     * Set <p>包含的模型数量</p>
     * @param ModelCount <p>包含的模型数量</p>
     */
    public void setModelCount(Long ModelCount) {
        this.ModelCount = ModelCount;
    }

    /**
     * Get <p>被引用的授权记录数</p> 
     * @return ReferencedByCount <p>被引用的授权记录数</p>
     */
    public Long getReferencedByCount() {
        return this.ReferencedByCount;
    }

    /**
     * Set <p>被引用的授权记录数</p>
     * @param ReferencedByCount <p>被引用的授权记录数</p>
     */
    public void setReferencedByCount(Long ReferencedByCount) {
        this.ReferencedByCount = ReferencedByCount;
    }

    /**
     * Get <p>创建时间</p> 
     * @return CreatedAt <p>创建时间</p>
     */
    public String getCreatedAt() {
        return this.CreatedAt;
    }

    /**
     * Set <p>创建时间</p>
     * @param CreatedAt <p>创建时间</p>
     */
    public void setCreatedAt(String CreatedAt) {
        this.CreatedAt = CreatedAt;
    }

    /**
     * Get <p>修改时间</p> 
     * @return UpdatedAt <p>修改时间</p>
     */
    public String getUpdatedAt() {
        return this.UpdatedAt;
    }

    /**
     * Set <p>修改时间</p>
     * @param UpdatedAt <p>修改时间</p>
     */
    public void setUpdatedAt(String UpdatedAt) {
        this.UpdatedAt = UpdatedAt;
    }

    /**
     * Get <p>模型 + 供应商明细</p> 
     * @return AllowedModels <p>模型 + 供应商明细</p>
     */
    public AIGWAllowedModel [] getAllowedModels() {
        return this.AllowedModels;
    }

    /**
     * Set <p>模型 + 供应商明细</p>
     * @param AllowedModels <p>模型 + 供应商明细</p>
     */
    public void setAllowedModels(AIGWAllowedModel [] AllowedModels) {
        this.AllowedModels = AllowedModels;
    }

    public AIGWMAGInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWMAGInfo(AIGWMAGInfo source) {
        if (source.MagId != null) {
            this.MagId = new String(source.MagId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ModelNames != null) {
            this.ModelNames = new String[source.ModelNames.length];
            for (int i = 0; i < source.ModelNames.length; i++) {
                this.ModelNames[i] = new String(source.ModelNames[i]);
            }
        }
        if (source.ModelCount != null) {
            this.ModelCount = new Long(source.ModelCount);
        }
        if (source.ReferencedByCount != null) {
            this.ReferencedByCount = new Long(source.ReferencedByCount);
        }
        if (source.CreatedAt != null) {
            this.CreatedAt = new String(source.CreatedAt);
        }
        if (source.UpdatedAt != null) {
            this.UpdatedAt = new String(source.UpdatedAt);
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
        this.setParamSimple(map, prefix + "MagId", this.MagId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArraySimple(map, prefix + "ModelNames.", this.ModelNames);
        this.setParamSimple(map, prefix + "ModelCount", this.ModelCount);
        this.setParamSimple(map, prefix + "ReferencedByCount", this.ReferencedByCount);
        this.setParamSimple(map, prefix + "CreatedAt", this.CreatedAt);
        this.setParamSimple(map, prefix + "UpdatedAt", this.UpdatedAt);
        this.setParamArrayObj(map, prefix + "AllowedModels.", this.AllowedModels);

    }
}

