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

public class QueryRun extends AbstractModel {

    /**
    * <p>结束时间戳(毫秒)</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>运行失败的错误信息</p>
    */
    @SerializedName("ErrorMessage")
    @Expose
    private String ErrorMessage;

    /**
    * <p>子查询执行记录</p>
    */
    @SerializedName("Executions")
    @Expose
    private QueryRunExecution [] Executions;

    /**
    * <p>SQL脚本ID</p>
    */
    @SerializedName("QueryId")
    @Expose
    private String QueryId;

    /**
    * <p>运行记录ID</p>
    */
    @SerializedName("RunId")
    @Expose
    private String RunId;

    /**
    * <p>运行记录名称</p>
    */
    @SerializedName("RunName")
    @Expose
    private String RunName;

    /**
    * <p>开始时间戳(毫秒)</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>运行状态</p><p>枚举值：</p><ul><li>FAILED： 运行失败</li><li>RUNNING： 运行中</li></ul>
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
    * <p>SQL语法标记快照：SPARK_SQL-Spark SQL语法(默认)，DORIS_SQL-Doris SQL语法</p><p>枚举值：</p><ul><li>SPARK_SQL： Spark SQL语法</li><li>DORIS_SQL： Doris SQL语法</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SqlSyntax")
    @Expose
    private String SqlSyntax;

    /**
     * Get <p>结束时间戳(毫秒)</p> 
     * @return EndTime <p>结束时间戳(毫秒)</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>结束时间戳(毫秒)</p>
     * @param EndTime <p>结束时间戳(毫秒)</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>运行失败的错误信息</p> 
     * @return ErrorMessage <p>运行失败的错误信息</p>
     */
    public String getErrorMessage() {
        return this.ErrorMessage;
    }

    /**
     * Set <p>运行失败的错误信息</p>
     * @param ErrorMessage <p>运行失败的错误信息</p>
     */
    public void setErrorMessage(String ErrorMessage) {
        this.ErrorMessage = ErrorMessage;
    }

    /**
     * Get <p>子查询执行记录</p> 
     * @return Executions <p>子查询执行记录</p>
     */
    public QueryRunExecution [] getExecutions() {
        return this.Executions;
    }

    /**
     * Set <p>子查询执行记录</p>
     * @param Executions <p>子查询执行记录</p>
     */
    public void setExecutions(QueryRunExecution [] Executions) {
        this.Executions = Executions;
    }

    /**
     * Get <p>SQL脚本ID</p> 
     * @return QueryId <p>SQL脚本ID</p>
     */
    public String getQueryId() {
        return this.QueryId;
    }

    /**
     * Set <p>SQL脚本ID</p>
     * @param QueryId <p>SQL脚本ID</p>
     */
    public void setQueryId(String QueryId) {
        this.QueryId = QueryId;
    }

    /**
     * Get <p>运行记录ID</p> 
     * @return RunId <p>运行记录ID</p>
     */
    public String getRunId() {
        return this.RunId;
    }

    /**
     * Set <p>运行记录ID</p>
     * @param RunId <p>运行记录ID</p>
     */
    public void setRunId(String RunId) {
        this.RunId = RunId;
    }

    /**
     * Get <p>运行记录名称</p> 
     * @return RunName <p>运行记录名称</p>
     */
    public String getRunName() {
        return this.RunName;
    }

    /**
     * Set <p>运行记录名称</p>
     * @param RunName <p>运行记录名称</p>
     */
    public void setRunName(String RunName) {
        this.RunName = RunName;
    }

    /**
     * Get <p>开始时间戳(毫秒)</p> 
     * @return StartTime <p>开始时间戳(毫秒)</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>开始时间戳(毫秒)</p>
     * @param StartTime <p>开始时间戳(毫秒)</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>运行状态</p><p>枚举值：</p><ul><li>FAILED： 运行失败</li><li>RUNNING： 运行中</li></ul> 
     * @return Status <p>运行状态</p><p>枚举值：</p><ul><li>FAILED： 运行失败</li><li>RUNNING： 运行中</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>运行状态</p><p>枚举值：</p><ul><li>FAILED： 运行失败</li><li>RUNNING： 运行中</li></ul>
     * @param Status <p>运行状态</p><p>枚举值：</p><ul><li>FAILED： 运行失败</li><li>RUNNING： 运行中</li></ul>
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

    /**
     * Get <p>SQL语法标记快照：SPARK_SQL-Spark SQL语法(默认)，DORIS_SQL-Doris SQL语法</p><p>枚举值：</p><ul><li>SPARK_SQL： Spark SQL语法</li><li>DORIS_SQL： Doris SQL语法</li></ul>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SqlSyntax <p>SQL语法标记快照：SPARK_SQL-Spark SQL语法(默认)，DORIS_SQL-Doris SQL语法</p><p>枚举值：</p><ul><li>SPARK_SQL： Spark SQL语法</li><li>DORIS_SQL： Doris SQL语法</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSqlSyntax() {
        return this.SqlSyntax;
    }

    /**
     * Set <p>SQL语法标记快照：SPARK_SQL-Spark SQL语法(默认)，DORIS_SQL-Doris SQL语法</p><p>枚举值：</p><ul><li>SPARK_SQL： Spark SQL语法</li><li>DORIS_SQL： Doris SQL语法</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SqlSyntax <p>SQL语法标记快照：SPARK_SQL-Spark SQL语法(默认)，DORIS_SQL-Doris SQL语法</p><p>枚举值：</p><ul><li>SPARK_SQL： Spark SQL语法</li><li>DORIS_SQL： Doris SQL语法</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSqlSyntax(String SqlSyntax) {
        this.SqlSyntax = SqlSyntax;
    }

    public QueryRun() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QueryRun(QueryRun source) {
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.ErrorMessage != null) {
            this.ErrorMessage = new String(source.ErrorMessage);
        }
        if (source.Executions != null) {
            this.Executions = new QueryRunExecution[source.Executions.length];
            for (int i = 0; i < source.Executions.length; i++) {
                this.Executions[i] = new QueryRunExecution(source.Executions[i]);
            }
        }
        if (source.QueryId != null) {
            this.QueryId = new String(source.QueryId);
        }
        if (source.RunId != null) {
            this.RunId = new String(source.RunId);
        }
        if (source.RunName != null) {
            this.RunName = new String(source.RunName);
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
        if (source.SqlSyntax != null) {
            this.SqlSyntax = new String(source.SqlSyntax);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "ErrorMessage", this.ErrorMessage);
        this.setParamArrayObj(map, prefix + "Executions.", this.Executions);
        this.setParamSimple(map, prefix + "QueryId", this.QueryId);
        this.setParamSimple(map, prefix + "RunId", this.RunId);
        this.setParamSimple(map, prefix + "RunName", this.RunName);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "TimeCost", this.TimeCost);
        this.setParamSimple(map, prefix + "SqlSyntax", this.SqlSyntax);

    }
}

