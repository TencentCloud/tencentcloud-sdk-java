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
package com.tencentcloudapi.emr.v20190103.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class StageInfoDetail extends AbstractModel {

    /**
    * <p>步骤</p>
    */
    @SerializedName("Stage")
    @Expose
    private String Stage;

    /**
    * <p>步骤名</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>是否展示</p>
    */
    @SerializedName("IsShow")
    @Expose
    private Boolean IsShow;

    /**
    * <p>是否子流程</p>
    */
    @SerializedName("IsSubFlow")
    @Expose
    private Boolean IsSubFlow;

    /**
    * <p>子流程标签</p>
    */
    @SerializedName("SubFlowFlag")
    @Expose
    private String SubFlowFlag;

    /**
    * <p>步骤运行状态：0:未开始 1:进行中 2:已完成 3:部分完成  -1:失败</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>步骤运行状态描述</p>
    */
    @SerializedName("Desc")
    @Expose
    private String Desc;

    /**
    * <p>运行进度</p>
    */
    @SerializedName("Progress")
    @Expose
    private Float Progress;

    /**
    * <p>结束时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Starttime")
    @Expose
    private String Starttime;

    /**
    * <p>开始时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Endtime")
    @Expose
    private String Endtime;

    /**
    * <p>是否有详情信息</p>
    */
    @SerializedName("HadWoodDetail")
    @Expose
    private Boolean HadWoodDetail;

    /**
    * <p>Wood子流程Id</p>
    */
    @SerializedName("WoodJobId")
    @Expose
    private Long WoodJobId;

    /**
    * <p>多语言版本Key</p>
    */
    @SerializedName("LanguageKey")
    @Expose
    private String LanguageKey;

    /**
    * <p>如果stage失败，失败原因</p>
    */
    @SerializedName("FailedReason")
    @Expose
    private String FailedReason;

    /**
    * <p>步骤耗时</p>
    */
    @SerializedName("TimeConsuming")
    @Expose
    private String TimeConsuming;

    /**
    * <p>id，前端用</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>结束时间</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>开始时间</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
     * Get <p>步骤</p> 
     * @return Stage <p>步骤</p>
     */
    public String getStage() {
        return this.Stage;
    }

    /**
     * Set <p>步骤</p>
     * @param Stage <p>步骤</p>
     */
    public void setStage(String Stage) {
        this.Stage = Stage;
    }

    /**
     * Get <p>步骤名</p> 
     * @return Name <p>步骤名</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>步骤名</p>
     * @param Name <p>步骤名</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>是否展示</p> 
     * @return IsShow <p>是否展示</p>
     */
    public Boolean getIsShow() {
        return this.IsShow;
    }

    /**
     * Set <p>是否展示</p>
     * @param IsShow <p>是否展示</p>
     */
    public void setIsShow(Boolean IsShow) {
        this.IsShow = IsShow;
    }

    /**
     * Get <p>是否子流程</p> 
     * @return IsSubFlow <p>是否子流程</p>
     */
    public Boolean getIsSubFlow() {
        return this.IsSubFlow;
    }

    /**
     * Set <p>是否子流程</p>
     * @param IsSubFlow <p>是否子流程</p>
     */
    public void setIsSubFlow(Boolean IsSubFlow) {
        this.IsSubFlow = IsSubFlow;
    }

    /**
     * Get <p>子流程标签</p> 
     * @return SubFlowFlag <p>子流程标签</p>
     */
    public String getSubFlowFlag() {
        return this.SubFlowFlag;
    }

    /**
     * Set <p>子流程标签</p>
     * @param SubFlowFlag <p>子流程标签</p>
     */
    public void setSubFlowFlag(String SubFlowFlag) {
        this.SubFlowFlag = SubFlowFlag;
    }

    /**
     * Get <p>步骤运行状态：0:未开始 1:进行中 2:已完成 3:部分完成  -1:失败</p> 
     * @return Status <p>步骤运行状态：0:未开始 1:进行中 2:已完成 3:部分完成  -1:失败</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>步骤运行状态：0:未开始 1:进行中 2:已完成 3:部分完成  -1:失败</p>
     * @param Status <p>步骤运行状态：0:未开始 1:进行中 2:已完成 3:部分完成  -1:失败</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>步骤运行状态描述</p> 
     * @return Desc <p>步骤运行状态描述</p>
     */
    public String getDesc() {
        return this.Desc;
    }

    /**
     * Set <p>步骤运行状态描述</p>
     * @param Desc <p>步骤运行状态描述</p>
     */
    public void setDesc(String Desc) {
        this.Desc = Desc;
    }

    /**
     * Get <p>运行进度</p> 
     * @return Progress <p>运行进度</p>
     */
    public Float getProgress() {
        return this.Progress;
    }

    /**
     * Set <p>运行进度</p>
     * @param Progress <p>运行进度</p>
     */
    public void setProgress(Float Progress) {
        this.Progress = Progress;
    }

    /**
     * Get <p>结束时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Starttime <p>结束时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStarttime() {
        return this.Starttime;
    }

    /**
     * Set <p>结束时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Starttime <p>结束时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStarttime(String Starttime) {
        this.Starttime = Starttime;
    }

    /**
     * Get <p>开始时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Endtime <p>开始时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEndtime() {
        return this.Endtime;
    }

    /**
     * Set <p>开始时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Endtime <p>开始时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEndtime(String Endtime) {
        this.Endtime = Endtime;
    }

    /**
     * Get <p>是否有详情信息</p> 
     * @return HadWoodDetail <p>是否有详情信息</p>
     */
    public Boolean getHadWoodDetail() {
        return this.HadWoodDetail;
    }

    /**
     * Set <p>是否有详情信息</p>
     * @param HadWoodDetail <p>是否有详情信息</p>
     */
    public void setHadWoodDetail(Boolean HadWoodDetail) {
        this.HadWoodDetail = HadWoodDetail;
    }

    /**
     * Get <p>Wood子流程Id</p> 
     * @return WoodJobId <p>Wood子流程Id</p>
     */
    public Long getWoodJobId() {
        return this.WoodJobId;
    }

    /**
     * Set <p>Wood子流程Id</p>
     * @param WoodJobId <p>Wood子流程Id</p>
     */
    public void setWoodJobId(Long WoodJobId) {
        this.WoodJobId = WoodJobId;
    }

    /**
     * Get <p>多语言版本Key</p> 
     * @return LanguageKey <p>多语言版本Key</p>
     */
    public String getLanguageKey() {
        return this.LanguageKey;
    }

    /**
     * Set <p>多语言版本Key</p>
     * @param LanguageKey <p>多语言版本Key</p>
     */
    public void setLanguageKey(String LanguageKey) {
        this.LanguageKey = LanguageKey;
    }

    /**
     * Get <p>如果stage失败，失败原因</p> 
     * @return FailedReason <p>如果stage失败，失败原因</p>
     */
    public String getFailedReason() {
        return this.FailedReason;
    }

    /**
     * Set <p>如果stage失败，失败原因</p>
     * @param FailedReason <p>如果stage失败，失败原因</p>
     */
    public void setFailedReason(String FailedReason) {
        this.FailedReason = FailedReason;
    }

    /**
     * Get <p>步骤耗时</p> 
     * @return TimeConsuming <p>步骤耗时</p>
     */
    public String getTimeConsuming() {
        return this.TimeConsuming;
    }

    /**
     * Set <p>步骤耗时</p>
     * @param TimeConsuming <p>步骤耗时</p>
     */
    public void setTimeConsuming(String TimeConsuming) {
        this.TimeConsuming = TimeConsuming;
    }

    /**
     * Get <p>id，前端用</p> 
     * @return Id <p>id，前端用</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>id，前端用</p>
     * @param Id <p>id，前端用</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>结束时间</p> 
     * @return EndTime <p>结束时间</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>结束时间</p>
     * @param EndTime <p>结束时间</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>开始时间</p> 
     * @return StartTime <p>开始时间</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>开始时间</p>
     * @param StartTime <p>开始时间</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    public StageInfoDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public StageInfoDetail(StageInfoDetail source) {
        if (source.Stage != null) {
            this.Stage = new String(source.Stage);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.IsShow != null) {
            this.IsShow = new Boolean(source.IsShow);
        }
        if (source.IsSubFlow != null) {
            this.IsSubFlow = new Boolean(source.IsSubFlow);
        }
        if (source.SubFlowFlag != null) {
            this.SubFlowFlag = new String(source.SubFlowFlag);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.Desc != null) {
            this.Desc = new String(source.Desc);
        }
        if (source.Progress != null) {
            this.Progress = new Float(source.Progress);
        }
        if (source.Starttime != null) {
            this.Starttime = new String(source.Starttime);
        }
        if (source.Endtime != null) {
            this.Endtime = new String(source.Endtime);
        }
        if (source.HadWoodDetail != null) {
            this.HadWoodDetail = new Boolean(source.HadWoodDetail);
        }
        if (source.WoodJobId != null) {
            this.WoodJobId = new Long(source.WoodJobId);
        }
        if (source.LanguageKey != null) {
            this.LanguageKey = new String(source.LanguageKey);
        }
        if (source.FailedReason != null) {
            this.FailedReason = new String(source.FailedReason);
        }
        if (source.TimeConsuming != null) {
            this.TimeConsuming = new String(source.TimeConsuming);
        }
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Stage", this.Stage);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "IsShow", this.IsShow);
        this.setParamSimple(map, prefix + "IsSubFlow", this.IsSubFlow);
        this.setParamSimple(map, prefix + "SubFlowFlag", this.SubFlowFlag);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Desc", this.Desc);
        this.setParamSimple(map, prefix + "Progress", this.Progress);
        this.setParamSimple(map, prefix + "Starttime", this.Starttime);
        this.setParamSimple(map, prefix + "Endtime", this.Endtime);
        this.setParamSimple(map, prefix + "HadWoodDetail", this.HadWoodDetail);
        this.setParamSimple(map, prefix + "WoodJobId", this.WoodJobId);
        this.setParamSimple(map, prefix + "LanguageKey", this.LanguageKey);
        this.setParamSimple(map, prefix + "FailedReason", this.FailedReason);
        this.setParamSimple(map, prefix + "TimeConsuming", this.TimeConsuming);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);

    }
}

