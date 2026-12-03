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

public class Baseline extends AbstractModel {

    /**
    * 基线标准ID，编辑时需要填写
    */
    @SerializedName("BaselineId")
    @Expose
    private String BaselineId;

    /**
    * 类别/来源：SUPPLIER(供应商)、OTHERS(其他)
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
    * 基线标准名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 类型：CAPABILITY(功能)、EFFICIENCY(性能)、QUALITY(效果)
    */
    @SerializedName("Category")
    @Expose
    private String Category;

    /**
    * 创建者信息
    */
    @SerializedName("Creator")
    @Expose
    private UserBriefInfo Creator;

    /**
    * 负责人列表
    */
    @SerializedName("AdministratorList")
    @Expose
    private UserBriefInfo [] AdministratorList;

    /**
    * 备注，最大长度512
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * 更新时间
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * 模型名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * 供应商名称，当Source为SUPPLIER时不为空，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头
    */
    @SerializedName("SupplierName")
    @Expose
    private String SupplierName;

    /**
    * 评测任务ID
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * 评测集基线指标的列表
    */
    @SerializedName("EvaluationSetBaselineList")
    @Expose
    private EvaluationSetBaseline [] EvaluationSetBaselineList;

    /**
    * 创建时间
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * 模型版本；历史数据允许为空
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
    * 模型卡型；历史数据允许为空
    */
    @SerializedName("GPUType")
    @Expose
    private String GPUType;

    /**
    * 配置管理中的模型 ID；与 SupplierId 同时非空表示 MANAGED，手工录入或历史数据允许为空
    */
    @SerializedName("EvaluationModelInfoId")
    @Expose
    private String EvaluationModelInfoId;

    /**
    * 配置管理中的供应商 ID；与 EvaluationModelInfoId 同时非空表示 MANAGED MANAGED 时后端使用配置覆盖 SupplierName、ModelName、Version 和 GPUType
    */
    @SerializedName("SupplierId")
    @Expose
    private String SupplierId;

    /**
     * Get 基线标准ID，编辑时需要填写 
     * @return BaselineId 基线标准ID，编辑时需要填写
     */
    public String getBaselineId() {
        return this.BaselineId;
    }

    /**
     * Set 基线标准ID，编辑时需要填写
     * @param BaselineId 基线标准ID，编辑时需要填写
     */
    public void setBaselineId(String BaselineId) {
        this.BaselineId = BaselineId;
    }

    /**
     * Get 类别/来源：SUPPLIER(供应商)、OTHERS(其他) 
     * @return Source 类别/来源：SUPPLIER(供应商)、OTHERS(其他)
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set 类别/来源：SUPPLIER(供应商)、OTHERS(其他)
     * @param Source 类别/来源：SUPPLIER(供应商)、OTHERS(其他)
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    /**
     * Get 基线标准名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头 
     * @return Name 基线标准名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 基线标准名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头
     * @param Name 基线标准名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 类型：CAPABILITY(功能)、EFFICIENCY(性能)、QUALITY(效果) 
     * @return Category 类型：CAPABILITY(功能)、EFFICIENCY(性能)、QUALITY(效果)
     */
    public String getCategory() {
        return this.Category;
    }

    /**
     * Set 类型：CAPABILITY(功能)、EFFICIENCY(性能)、QUALITY(效果)
     * @param Category 类型：CAPABILITY(功能)、EFFICIENCY(性能)、QUALITY(效果)
     */
    public void setCategory(String Category) {
        this.Category = Category;
    }

    /**
     * Get 创建者信息 
     * @return Creator 创建者信息
     */
    public UserBriefInfo getCreator() {
        return this.Creator;
    }

    /**
     * Set 创建者信息
     * @param Creator 创建者信息
     */
    public void setCreator(UserBriefInfo Creator) {
        this.Creator = Creator;
    }

    /**
     * Get 负责人列表 
     * @return AdministratorList 负责人列表
     */
    public UserBriefInfo [] getAdministratorList() {
        return this.AdministratorList;
    }

    /**
     * Set 负责人列表
     * @param AdministratorList 负责人列表
     */
    public void setAdministratorList(UserBriefInfo [] AdministratorList) {
        this.AdministratorList = AdministratorList;
    }

    /**
     * Get 备注，最大长度512 
     * @return Description 备注，最大长度512
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set 备注，最大长度512
     * @param Description 备注，最大长度512
     */
    public void setDescription(String Description) {
        this.Description = Description;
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
     * Get 模型名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头 
     * @return ModelName 模型名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set 模型名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头
     * @param ModelName 模型名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get 供应商名称，当Source为SUPPLIER时不为空，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头 
     * @return SupplierName 供应商名称，当Source为SUPPLIER时不为空，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头
     */
    public String getSupplierName() {
        return this.SupplierName;
    }

    /**
     * Set 供应商名称，当Source为SUPPLIER时不为空，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头
     * @param SupplierName 供应商名称，当Source为SUPPLIER时不为空，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头
     */
    public void setSupplierName(String SupplierName) {
        this.SupplierName = SupplierName;
    }

    /**
     * Get 评测任务ID 
     * @return TaskId 评测任务ID
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set 评测任务ID
     * @param TaskId 评测任务ID
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get 评测集基线指标的列表 
     * @return EvaluationSetBaselineList 评测集基线指标的列表
     */
    public EvaluationSetBaseline [] getEvaluationSetBaselineList() {
        return this.EvaluationSetBaselineList;
    }

    /**
     * Set 评测集基线指标的列表
     * @param EvaluationSetBaselineList 评测集基线指标的列表
     */
    public void setEvaluationSetBaselineList(EvaluationSetBaseline [] EvaluationSetBaselineList) {
        this.EvaluationSetBaselineList = EvaluationSetBaselineList;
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

    /**
     * Get 模型版本；历史数据允许为空 
     * @return Version 模型版本；历史数据允许为空
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set 模型版本；历史数据允许为空
     * @param Version 模型版本；历史数据允许为空
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    /**
     * Get 模型卡型；历史数据允许为空 
     * @return GPUType 模型卡型；历史数据允许为空
     */
    public String getGPUType() {
        return this.GPUType;
    }

    /**
     * Set 模型卡型；历史数据允许为空
     * @param GPUType 模型卡型；历史数据允许为空
     */
    public void setGPUType(String GPUType) {
        this.GPUType = GPUType;
    }

    /**
     * Get 配置管理中的模型 ID；与 SupplierId 同时非空表示 MANAGED，手工录入或历史数据允许为空 
     * @return EvaluationModelInfoId 配置管理中的模型 ID；与 SupplierId 同时非空表示 MANAGED，手工录入或历史数据允许为空
     */
    public String getEvaluationModelInfoId() {
        return this.EvaluationModelInfoId;
    }

    /**
     * Set 配置管理中的模型 ID；与 SupplierId 同时非空表示 MANAGED，手工录入或历史数据允许为空
     * @param EvaluationModelInfoId 配置管理中的模型 ID；与 SupplierId 同时非空表示 MANAGED，手工录入或历史数据允许为空
     */
    public void setEvaluationModelInfoId(String EvaluationModelInfoId) {
        this.EvaluationModelInfoId = EvaluationModelInfoId;
    }

    /**
     * Get 配置管理中的供应商 ID；与 EvaluationModelInfoId 同时非空表示 MANAGED MANAGED 时后端使用配置覆盖 SupplierName、ModelName、Version 和 GPUType 
     * @return SupplierId 配置管理中的供应商 ID；与 EvaluationModelInfoId 同时非空表示 MANAGED MANAGED 时后端使用配置覆盖 SupplierName、ModelName、Version 和 GPUType
     */
    public String getSupplierId() {
        return this.SupplierId;
    }

    /**
     * Set 配置管理中的供应商 ID；与 EvaluationModelInfoId 同时非空表示 MANAGED MANAGED 时后端使用配置覆盖 SupplierName、ModelName、Version 和 GPUType
     * @param SupplierId 配置管理中的供应商 ID；与 EvaluationModelInfoId 同时非空表示 MANAGED MANAGED 时后端使用配置覆盖 SupplierName、ModelName、Version 和 GPUType
     */
    public void setSupplierId(String SupplierId) {
        this.SupplierId = SupplierId;
    }

    public Baseline() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Baseline(Baseline source) {
        if (source.BaselineId != null) {
            this.BaselineId = new String(source.BaselineId);
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Category != null) {
            this.Category = new String(source.Category);
        }
        if (source.Creator != null) {
            this.Creator = new UserBriefInfo(source.Creator);
        }
        if (source.AdministratorList != null) {
            this.AdministratorList = new UserBriefInfo[source.AdministratorList.length];
            for (int i = 0; i < source.AdministratorList.length; i++) {
                this.AdministratorList[i] = new UserBriefInfo(source.AdministratorList[i]);
            }
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.SupplierName != null) {
            this.SupplierName = new String(source.SupplierName);
        }
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.EvaluationSetBaselineList != null) {
            this.EvaluationSetBaselineList = new EvaluationSetBaseline[source.EvaluationSetBaselineList.length];
            for (int i = 0; i < source.EvaluationSetBaselineList.length; i++) {
                this.EvaluationSetBaselineList[i] = new EvaluationSetBaseline(source.EvaluationSetBaselineList[i]);
            }
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
        if (source.GPUType != null) {
            this.GPUType = new String(source.GPUType);
        }
        if (source.EvaluationModelInfoId != null) {
            this.EvaluationModelInfoId = new String(source.EvaluationModelInfoId);
        }
        if (source.SupplierId != null) {
            this.SupplierId = new String(source.SupplierId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "BaselineId", this.BaselineId);
        this.setParamSimple(map, prefix + "Source", this.Source);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Category", this.Category);
        this.setParamObj(map, prefix + "Creator.", this.Creator);
        this.setParamArrayObj(map, prefix + "AdministratorList.", this.AdministratorList);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "SupplierName", this.SupplierName);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamArrayObj(map, prefix + "EvaluationSetBaselineList.", this.EvaluationSetBaselineList);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "GPUType", this.GPUType);
        this.setParamSimple(map, prefix + "EvaluationModelInfoId", this.EvaluationModelInfoId);
        this.setParamSimple(map, prefix + "SupplierId", this.SupplierId);

    }
}

