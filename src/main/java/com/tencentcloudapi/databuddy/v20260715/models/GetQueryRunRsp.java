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
    * 执行内容
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
    * 执行耗时(毫秒)
    */
    @SerializedName("CostTime")
    @Expose
    private String CostTime;

    /**
    * 执行开始时间
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * Dashboard 配置
    */
    @SerializedName("DashBoardConf")
    @Expose
    private String DashBoardConf;

    /**
    * 结果数据
    */
    @SerializedName("Data")
    @Expose
    private String Data;

    /**
    * 结果文件路径
    */
    @SerializedName("ResultFilePath")
    @Expose
    private String ResultFilePath;

    /**
    * 结果字段列表
    */
    @SerializedName("ResultSchema")
    @Expose
    private QueryResultColumn [] ResultSchema;

    /**
    * 结果总行数
    */
    @SerializedName("TotalCount")
    @Expose
    private String TotalCount;

    /**
     * Get 执行内容 
     * @return Content 执行内容
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set 执行内容
     * @param Content 执行内容
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    /**
     * Get 执行耗时(毫秒) 
     * @return CostTime 执行耗时(毫秒)
     */
    public String getCostTime() {
        return this.CostTime;
    }

    /**
     * Set 执行耗时(毫秒)
     * @param CostTime 执行耗时(毫秒)
     */
    public void setCostTime(String CostTime) {
        this.CostTime = CostTime;
    }

    /**
     * Get 执行开始时间 
     * @return CreateTime 执行开始时间
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set 执行开始时间
     * @param CreateTime 执行开始时间
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get Dashboard 配置 
     * @return DashBoardConf Dashboard 配置
     */
    public String getDashBoardConf() {
        return this.DashBoardConf;
    }

    /**
     * Set Dashboard 配置
     * @param DashBoardConf Dashboard 配置
     */
    public void setDashBoardConf(String DashBoardConf) {
        this.DashBoardConf = DashBoardConf;
    }

    /**
     * Get 结果数据 
     * @return Data 结果数据
     */
    public String getData() {
        return this.Data;
    }

    /**
     * Set 结果数据
     * @param Data 结果数据
     */
    public void setData(String Data) {
        this.Data = Data;
    }

    /**
     * Get 结果文件路径 
     * @return ResultFilePath 结果文件路径
     */
    public String getResultFilePath() {
        return this.ResultFilePath;
    }

    /**
     * Set 结果文件路径
     * @param ResultFilePath 结果文件路径
     */
    public void setResultFilePath(String ResultFilePath) {
        this.ResultFilePath = ResultFilePath;
    }

    /**
     * Get 结果字段列表 
     * @return ResultSchema 结果字段列表
     */
    public QueryResultColumn [] getResultSchema() {
        return this.ResultSchema;
    }

    /**
     * Set 结果字段列表
     * @param ResultSchema 结果字段列表
     */
    public void setResultSchema(QueryResultColumn [] ResultSchema) {
        this.ResultSchema = ResultSchema;
    }

    /**
     * Get 结果总行数 
     * @return TotalCount 结果总行数
     */
    public String getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set 结果总行数
     * @param TotalCount 结果总行数
     */
    public void setTotalCount(String TotalCount) {
        this.TotalCount = TotalCount;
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

    }
}

