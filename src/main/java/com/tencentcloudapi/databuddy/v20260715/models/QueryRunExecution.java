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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class QueryRunExecution extends AbstractModel {

    /**
    * <p>子查询执行内容</p>
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
    * <p>结束执行时间(秒)</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>执行失败的错误信息</p>
    */
    @SerializedName("ErrorMessage")
    @Expose
    private String ErrorMessage;

    /**
    * <p>子查询执行ID</p>
    */
    @SerializedName("ExecutionId")
    @Expose
    private String ExecutionId;

    /**
    * <p>子查询名称</p>
    */
    @SerializedName("ExecutionName")
    @Expose
    private String ExecutionName;

    /**
    * <p>开始执行时间(秒)</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>子查询状态</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>执行耗时(毫秒)</p>
    */
    @SerializedName("TimeCost")
    @Expose
    private String TimeCost;

    /**
     * Get <p>子查询执行内容</p> 
     * @return Content <p>子查询执行内容</p>
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set <p>子查询执行内容</p>
     * @param Content <p>子查询执行内容</p>
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    /**
     * Get <p>结束执行时间(秒)</p> 
     * @return EndTime <p>结束执行时间(秒)</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>结束执行时间(秒)</p>
     * @param EndTime <p>结束执行时间(秒)</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>执行失败的错误信息</p> 
     * @return ErrorMessage <p>执行失败的错误信息</p>
     */
    public String getErrorMessage() {
        return this.ErrorMessage;
    }

    /**
     * Set <p>执行失败的错误信息</p>
     * @param ErrorMessage <p>执行失败的错误信息</p>
     */
    public void setErrorMessage(String ErrorMessage) {
        this.ErrorMessage = ErrorMessage;
    }

    /**
     * Get <p>子查询执行ID</p> 
     * @return ExecutionId <p>子查询执行ID</p>
     */
    public String getExecutionId() {
        return this.ExecutionId;
    }

    /**
     * Set <p>子查询执行ID</p>
     * @param ExecutionId <p>子查询执行ID</p>
     */
    public void setExecutionId(String ExecutionId) {
        this.ExecutionId = ExecutionId;
    }

    /**
     * Get <p>子查询名称</p> 
     * @return ExecutionName <p>子查询名称</p>
     */
    public String getExecutionName() {
        return this.ExecutionName;
    }

    /**
     * Set <p>子查询名称</p>
     * @param ExecutionName <p>子查询名称</p>
     */
    public void setExecutionName(String ExecutionName) {
        this.ExecutionName = ExecutionName;
    }

    /**
     * Get <p>开始执行时间(秒)</p> 
     * @return StartTime <p>开始执行时间(秒)</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>开始执行时间(秒)</p>
     * @param StartTime <p>开始执行时间(秒)</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>子查询状态</p> 
     * @return Status <p>子查询状态</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>子查询状态</p>
     * @param Status <p>子查询状态</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>执行耗时(毫秒)</p> 
     * @return TimeCost <p>执行耗时(毫秒)</p>
     */
    public String getTimeCost() {
        return this.TimeCost;
    }

    /**
     * Set <p>执行耗时(毫秒)</p>
     * @param TimeCost <p>执行耗时(毫秒)</p>
     */
    public void setTimeCost(String TimeCost) {
        this.TimeCost = TimeCost;
    }

    public QueryRunExecution() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QueryRunExecution(QueryRunExecution source) {
        if (source.Content != null) {
            this.Content = new String(source.Content);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.ErrorMessage != null) {
            this.ErrorMessage = new String(source.ErrorMessage);
        }
        if (source.ExecutionId != null) {
            this.ExecutionId = new String(source.ExecutionId);
        }
        if (source.ExecutionName != null) {
            this.ExecutionName = new String(source.ExecutionName);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.TimeCost != null) {
            this.TimeCost = new String(source.TimeCost);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Content", this.Content);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "ErrorMessage", this.ErrorMessage);
        this.setParamSimple(map, prefix + "ExecutionId", this.ExecutionId);
        this.setParamSimple(map, prefix + "ExecutionName", this.ExecutionName);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "TimeCost", this.TimeCost);

    }
}

