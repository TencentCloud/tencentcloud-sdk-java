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

public class EvalModelInfo extends AbstractModel {

    /**
    * 模型名称
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 模型版本
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
    * 模型部署使用的卡型
    */
    @SerializedName("GPUType")
    @Expose
    private String GPUType;

    /**
    * 模型描述
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * 创建响应和查询响应返回；单独修改模型时必填
    */
    @SerializedName("ModelInfoId")
    @Expose
    private String ModelInfoId;

    /**
    * 查询响应返回；单独修改模型时用于校验所属供应商
    */
    @SerializedName("SupplierId")
    @Expose
    private String SupplierId;

    /**
    * 创建者
    */
    @SerializedName("Creator")
    @Expose
    private UserBriefInfo Creator;

    /**
    * 更新时间
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * 创建时间
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
     * Get 模型名称 
     * @return Name 模型名称
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 模型名称
     * @param Name 模型名称
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 模型版本 
     * @return Version 模型版本
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set 模型版本
     * @param Version 模型版本
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    /**
     * Get 模型部署使用的卡型 
     * @return GPUType 模型部署使用的卡型
     */
    public String getGPUType() {
        return this.GPUType;
    }

    /**
     * Set 模型部署使用的卡型
     * @param GPUType 模型部署使用的卡型
     */
    public void setGPUType(String GPUType) {
        this.GPUType = GPUType;
    }

    /**
     * Get 模型描述 
     * @return Description 模型描述
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set 模型描述
     * @param Description 模型描述
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get 创建响应和查询响应返回；单独修改模型时必填 
     * @return ModelInfoId 创建响应和查询响应返回；单独修改模型时必填
     */
    public String getModelInfoId() {
        return this.ModelInfoId;
    }

    /**
     * Set 创建响应和查询响应返回；单独修改模型时必填
     * @param ModelInfoId 创建响应和查询响应返回；单独修改模型时必填
     */
    public void setModelInfoId(String ModelInfoId) {
        this.ModelInfoId = ModelInfoId;
    }

    /**
     * Get 查询响应返回；单独修改模型时用于校验所属供应商 
     * @return SupplierId 查询响应返回；单独修改模型时用于校验所属供应商
     */
    public String getSupplierId() {
        return this.SupplierId;
    }

    /**
     * Set 查询响应返回；单独修改模型时用于校验所属供应商
     * @param SupplierId 查询响应返回；单独修改模型时用于校验所属供应商
     */
    public void setSupplierId(String SupplierId) {
        this.SupplierId = SupplierId;
    }

    /**
     * Get 创建者 
     * @return Creator 创建者
     */
    public UserBriefInfo getCreator() {
        return this.Creator;
    }

    /**
     * Set 创建者
     * @param Creator 创建者
     */
    public void setCreator(UserBriefInfo Creator) {
        this.Creator = Creator;
    }

    /**
     * Get 更新时间 
     * @return UpdateTime 更新时间
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set 更新时间
     * @param UpdateTime 更新时间
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get 创建时间 
     * @return CreateTime 创建时间
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set 创建时间
     * @param CreateTime 创建时间
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    public EvalModelInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvalModelInfo(EvalModelInfo source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
        if (source.GPUType != null) {
            this.GPUType = new String(source.GPUType);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ModelInfoId != null) {
            this.ModelInfoId = new String(source.ModelInfoId);
        }
        if (source.SupplierId != null) {
            this.SupplierId = new String(source.SupplierId);
        }
        if (source.Creator != null) {
            this.Creator = new UserBriefInfo(source.Creator);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "GPUType", this.GPUType);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "ModelInfoId", this.ModelInfoId);
        this.setParamSimple(map, prefix + "SupplierId", this.SupplierId);
        this.setParamObj(map, prefix + "Creator.", this.Creator);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);

    }
}

