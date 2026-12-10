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

public class GetQueryRunRsp extends AbstractModel {

    /**
    * <p>执行内容</p>
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
    * <p>执行耗时(毫秒)</p>
    */
    @SerializedName("CostTime")
    @Expose
    private String CostTime;

    /**
    * <p>执行开始时间</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Dashboard 配置</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DashBoardConf")
    @Expose
    private String DashBoardConf;

    /**
    * <p>结果数据</p>
    */
    @SerializedName("Data")
    @Expose
    private String Data;

    /**
    * <p>结果文件路径</p>
    */
    @SerializedName("ResultFilePath")
    @Expose
    private String ResultFilePath;

    /**
    * <p>结果字段列表</p>
    */
    @SerializedName("ResultSchema")
    @Expose
    private QueryResultColumn [] ResultSchema;

    /**
    * <p>结果总行数</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private String TotalCount;

    /**
    * <p>Dashboard 配置</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DashboardConf")
    @Expose
    private String DashboardConf;

    /**
     * Get <p>执行内容</p> 
     * @return Content <p>执行内容</p>
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set <p>执行内容</p>
     * @param Content <p>执行内容</p>
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    /**
     * Get <p>执行耗时(毫秒)</p> 
     * @return CostTime <p>执行耗时(毫秒)</p>
     */
    public String getCostTime() {
        return this.CostTime;
    }

    /**
     * Set <p>执行耗时(毫秒)</p>
     * @param CostTime <p>执行耗时(毫秒)</p>
     */
    public void setCostTime(String CostTime) {
        this.CostTime = CostTime;
    }

    /**
     * Get <p>执行开始时间</p> 
     * @return CreateTime <p>执行开始时间</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>执行开始时间</p>
     * @param CreateTime <p>执行开始时间</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Dashboard 配置</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DashBoardConf <p>Dashboard 配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDashBoardConf() {
        return this.DashBoardConf;
    }

    /**
     * Set <p>Dashboard 配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DashBoardConf <p>Dashboard 配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDashBoardConf(String DashBoardConf) {
        this.DashBoardConf = DashBoardConf;
    }

    /**
     * Get <p>结果数据</p> 
     * @return Data <p>结果数据</p>
     */
    public String getData() {
        return this.Data;
    }

    /**
     * Set <p>结果数据</p>
     * @param Data <p>结果数据</p>
     */
    public void setData(String Data) {
        this.Data = Data;
    }

    /**
     * Get <p>结果文件路径</p> 
     * @return ResultFilePath <p>结果文件路径</p>
     */
    public String getResultFilePath() {
        return this.ResultFilePath;
    }

    /**
     * Set <p>结果文件路径</p>
     * @param ResultFilePath <p>结果文件路径</p>
     */
    public void setResultFilePath(String ResultFilePath) {
        this.ResultFilePath = ResultFilePath;
    }

    /**
     * Get <p>结果字段列表</p> 
     * @return ResultSchema <p>结果字段列表</p>
     */
    public QueryResultColumn [] getResultSchema() {
        return this.ResultSchema;
    }

    /**
     * Set <p>结果字段列表</p>
     * @param ResultSchema <p>结果字段列表</p>
     */
    public void setResultSchema(QueryResultColumn [] ResultSchema) {
        this.ResultSchema = ResultSchema;
    }

    /**
     * Get <p>结果总行数</p> 
     * @return TotalCount <p>结果总行数</p>
     */
    public String getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>结果总行数</p>
     * @param TotalCount <p>结果总行数</p>
     */
    public void setTotalCount(String TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>Dashboard 配置</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DashboardConf <p>Dashboard 配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDashboardConf() {
        return this.DashboardConf;
    }

    /**
     * Set <p>Dashboard 配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DashboardConf <p>Dashboard 配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDashboardConf(String DashboardConf) {
        this.DashboardConf = DashboardConf;
    }

    public GetQueryRunRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetQueryRunRsp(GetQueryRunRsp source) {
        if (source.Content != null) {
            this.Content = new String(source.Content);
        }
        if (source.CostTime != null) {
            this.CostTime = new String(source.CostTime);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.DashBoardConf != null) {
            this.DashBoardConf = new String(source.DashBoardConf);
        }
        if (source.Data != null) {
            this.Data = new String(source.Data);
        }
        if (source.ResultFilePath != null) {
            this.ResultFilePath = new String(source.ResultFilePath);
        }
        if (source.ResultSchema != null) {
            this.ResultSchema = new QueryResultColumn[source.ResultSchema.length];
            for (int i = 0; i < source.ResultSchema.length; i++) {
                this.ResultSchema[i] = new QueryResultColumn(source.ResultSchema[i]);
            }
        }
        if (source.TotalCount != null) {
            this.TotalCount = new String(source.TotalCount);
        }
        if (source.DashboardConf != null) {
            this.DashboardConf = new String(source.DashboardConf);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Content", this.Content);
        this.setParamSimple(map, prefix + "CostTime", this.CostTime);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "DashBoardConf", this.DashBoardConf);
        this.setParamSimple(map, prefix + "Data", this.Data);
        this.setParamSimple(map, prefix + "ResultFilePath", this.ResultFilePath);
        this.setParamArrayObj(map, prefix + "ResultSchema.", this.ResultSchema);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "DashboardConf", this.DashboardConf);

    }
}

