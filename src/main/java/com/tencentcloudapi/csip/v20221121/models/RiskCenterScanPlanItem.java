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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RiskCenterScanPlanItem extends AbstractModel {

    /**
    * 扫描计划ID
    */
    @SerializedName("ID")
    @Expose
    private Long ID;

    /**
    * 计划创建者appid
    */
    @SerializedName("CreateAppID")
    @Expose
    private Long CreateAppID;

    /**
    * 扫描计划名称
    */
    @SerializedName("ScanPlanName")
    @Expose
    private String ScanPlanName;

    /**
    * 扫描计划表达式
    */
    @SerializedName("ScanPlanContent")
    @Expose
    private String ScanPlanContent;

    /**
    *  扫描模块(1:网络扫描;2:agentless扫描)
    */
    @SerializedName("ScanModule")
    @Expose
    private Long ScanModule;

    /**
    * 扫描项目
    */
    @SerializedName("ScanItem")
    @Expose
    private String ScanItem;

    /**
    * 扫描资产类型(0:全部资产;1:剔除资产;2:自选资产;3:核心资产)
    */
    @SerializedName("ScanAssetType")
    @Expose
    private Long ScanAssetType;

    /**
    * 扫描指定账号数量
    */
    @SerializedName("TargetAppIDCount")
    @Expose
    private Long TargetAppIDCount;

    /**
    * 扫描资产数量
    */
    @SerializedName("AssetCount")
    @Expose
    private Long AssetCount;

    /**
    * 剔除资产数量
    */
    @SerializedName("ExcludeAssetCount")
    @Expose
    private Long ExcludeAssetCount;

    /**
    * 扫描计划开启状态
    */
    @SerializedName("ScanPlanStatus")
    @Expose
    private String ScanPlanStatus;

    /**
    * 计划已执行任务数量
    */
    @SerializedName("TaskCount")
    @Expose
    private Long TaskCount;

    /**
    * 时区
    */
    @SerializedName("ScanPlanTimezone")
    @Expose
    private String ScanPlanTimezone;

    /**
     * Get 扫描计划ID 
     * @return ID 扫描计划ID
     */
    public Long getID() {
        return this.ID;
    }

    /**
     * Set 扫描计划ID
     * @param ID 扫描计划ID
     */
    public void setID(Long ID) {
        this.ID = ID;
    }

    /**
     * Get 计划创建者appid 
     * @return CreateAppID 计划创建者appid
     */
    public Long getCreateAppID() {
        return this.CreateAppID;
    }

    /**
     * Set 计划创建者appid
     * @param CreateAppID 计划创建者appid
     */
    public void setCreateAppID(Long CreateAppID) {
        this.CreateAppID = CreateAppID;
    }

    /**
     * Get 扫描计划名称 
     * @return ScanPlanName 扫描计划名称
     */
    public String getScanPlanName() {
        return this.ScanPlanName;
    }

    /**
     * Set 扫描计划名称
     * @param ScanPlanName 扫描计划名称
     */
    public void setScanPlanName(String ScanPlanName) {
        this.ScanPlanName = ScanPlanName;
    }

    /**
     * Get 扫描计划表达式 
     * @return ScanPlanContent 扫描计划表达式
     */
    public String getScanPlanContent() {
        return this.ScanPlanContent;
    }

    /**
     * Set 扫描计划表达式
     * @param ScanPlanContent 扫描计划表达式
     */
    public void setScanPlanContent(String ScanPlanContent) {
        this.ScanPlanContent = ScanPlanContent;
    }

    /**
     * Get  扫描模块(1:网络扫描;2:agentless扫描) 
     * @return ScanModule  扫描模块(1:网络扫描;2:agentless扫描)
     */
    public Long getScanModule() {
        return this.ScanModule;
    }

    /**
     * Set  扫描模块(1:网络扫描;2:agentless扫描)
     * @param ScanModule  扫描模块(1:网络扫描;2:agentless扫描)
     */
    public void setScanModule(Long ScanModule) {
        this.ScanModule = ScanModule;
    }

    /**
     * Get 扫描项目 
     * @return ScanItem 扫描项目
     */
    public String getScanItem() {
        return this.ScanItem;
    }

    /**
     * Set 扫描项目
     * @param ScanItem 扫描项目
     */
    public void setScanItem(String ScanItem) {
        this.ScanItem = ScanItem;
    }

    /**
     * Get 扫描资产类型(0:全部资产;1:剔除资产;2:自选资产;3:核心资产) 
     * @return ScanAssetType 扫描资产类型(0:全部资产;1:剔除资产;2:自选资产;3:核心资产)
     */
    public Long getScanAssetType() {
        return this.ScanAssetType;
    }

    /**
     * Set 扫描资产类型(0:全部资产;1:剔除资产;2:自选资产;3:核心资产)
     * @param ScanAssetType 扫描资产类型(0:全部资产;1:剔除资产;2:自选资产;3:核心资产)
     */
    public void setScanAssetType(Long ScanAssetType) {
        this.ScanAssetType = ScanAssetType;
    }

    /**
     * Get 扫描指定账号数量 
     * @return TargetAppIDCount 扫描指定账号数量
     */
    public Long getTargetAppIDCount() {
        return this.TargetAppIDCount;
    }

    /**
     * Set 扫描指定账号数量
     * @param TargetAppIDCount 扫描指定账号数量
     */
    public void setTargetAppIDCount(Long TargetAppIDCount) {
        this.TargetAppIDCount = TargetAppIDCount;
    }

    /**
     * Get 扫描资产数量 
     * @return AssetCount 扫描资产数量
     */
    public Long getAssetCount() {
        return this.AssetCount;
    }

    /**
     * Set 扫描资产数量
     * @param AssetCount 扫描资产数量
     */
    public void setAssetCount(Long AssetCount) {
        this.AssetCount = AssetCount;
    }

    /**
     * Get 剔除资产数量 
     * @return ExcludeAssetCount 剔除资产数量
     */
    public Long getExcludeAssetCount() {
        return this.ExcludeAssetCount;
    }

    /**
     * Set 剔除资产数量
     * @param ExcludeAssetCount 剔除资产数量
     */
    public void setExcludeAssetCount(Long ExcludeAssetCount) {
        this.ExcludeAssetCount = ExcludeAssetCount;
    }

    /**
     * Get 扫描计划开启状态 
     * @return ScanPlanStatus 扫描计划开启状态
     */
    public String getScanPlanStatus() {
        return this.ScanPlanStatus;
    }

    /**
     * Set 扫描计划开启状态
     * @param ScanPlanStatus 扫描计划开启状态
     */
    public void setScanPlanStatus(String ScanPlanStatus) {
        this.ScanPlanStatus = ScanPlanStatus;
    }

    /**
     * Get 计划已执行任务数量 
     * @return TaskCount 计划已执行任务数量
     */
    public Long getTaskCount() {
        return this.TaskCount;
    }

    /**
     * Set 计划已执行任务数量
     * @param TaskCount 计划已执行任务数量
     */
    public void setTaskCount(Long TaskCount) {
        this.TaskCount = TaskCount;
    }

    /**
     * Get 时区 
     * @return ScanPlanTimezone 时区
     */
    public String getScanPlanTimezone() {
        return this.ScanPlanTimezone;
    }

    /**
     * Set 时区
     * @param ScanPlanTimezone 时区
     */
    public void setScanPlanTimezone(String ScanPlanTimezone) {
        this.ScanPlanTimezone = ScanPlanTimezone;
    }

    public RiskCenterScanPlanItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RiskCenterScanPlanItem(RiskCenterScanPlanItem source) {
        if (source.ID != null) {
            this.ID = new Long(source.ID);
        }
        if (source.CreateAppID != null) {
            this.CreateAppID = new Long(source.CreateAppID);
        }
        if (source.ScanPlanName != null) {
            this.ScanPlanName = new String(source.ScanPlanName);
        }
        if (source.ScanPlanContent != null) {
            this.ScanPlanContent = new String(source.ScanPlanContent);
        }
        if (source.ScanModule != null) {
            this.ScanModule = new Long(source.ScanModule);
        }
        if (source.ScanItem != null) {
            this.ScanItem = new String(source.ScanItem);
        }
        if (source.ScanAssetType != null) {
            this.ScanAssetType = new Long(source.ScanAssetType);
        }
        if (source.TargetAppIDCount != null) {
            this.TargetAppIDCount = new Long(source.TargetAppIDCount);
        }
        if (source.AssetCount != null) {
            this.AssetCount = new Long(source.AssetCount);
        }
        if (source.ExcludeAssetCount != null) {
            this.ExcludeAssetCount = new Long(source.ExcludeAssetCount);
        }
        if (source.ScanPlanStatus != null) {
            this.ScanPlanStatus = new String(source.ScanPlanStatus);
        }
        if (source.TaskCount != null) {
            this.TaskCount = new Long(source.TaskCount);
        }
        if (source.ScanPlanTimezone != null) {
            this.ScanPlanTimezone = new String(source.ScanPlanTimezone);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ID", this.ID);
        this.setParamSimple(map, prefix + "CreateAppID", this.CreateAppID);
        this.setParamSimple(map, prefix + "ScanPlanName", this.ScanPlanName);
        this.setParamSimple(map, prefix + "ScanPlanContent", this.ScanPlanContent);
        this.setParamSimple(map, prefix + "ScanModule", this.ScanModule);
        this.setParamSimple(map, prefix + "ScanItem", this.ScanItem);
        this.setParamSimple(map, prefix + "ScanAssetType", this.ScanAssetType);
        this.setParamSimple(map, prefix + "TargetAppIDCount", this.TargetAppIDCount);
        this.setParamSimple(map, prefix + "AssetCount", this.AssetCount);
        this.setParamSimple(map, prefix + "ExcludeAssetCount", this.ExcludeAssetCount);
        this.setParamSimple(map, prefix + "ScanPlanStatus", this.ScanPlanStatus);
        this.setParamSimple(map, prefix + "TaskCount", this.TaskCount);
        this.setParamSimple(map, prefix + "ScanPlanTimezone", this.ScanPlanTimezone);

    }
}

