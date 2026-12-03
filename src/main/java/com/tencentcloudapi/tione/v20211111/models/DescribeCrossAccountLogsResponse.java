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

public class DescribeCrossAccountLogsResponse extends AbstractModel {

    /**
    * 透传本次接口返回的 Context 值
    */
    @SerializedName("Context")
    @Expose
    private String Context;

    /**
    * 符合检索条件的日志是否已全部返回
    */
    @SerializedName("ListOver")
    @Expose
    private Boolean ListOver;

    /**
    * 返回的是否为统计分析（SQL）结果
    */
    @SerializedName("Analysis")
    @Expose
    private Boolean Analysis;

    /**
    * 匹配检索条件的原始日志
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Results")
    @Expose
    private ClsLogInfo [] Results;

    /**
    * 日志统计分析结果的列名（UseNewAnalysis 为 false 时生效）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ColNames")
    @Expose
    private String [] ColNames;

    /**
    * 日志统计分析结果（UseNewAnalysis 为 false 时生效）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AnalysisResults")
    @Expose
    private ClsLogItems [] AnalysisResults;

    /**
    * 日志统计分析结果（UseNewAnalysis 为 true 时生效）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AnalysisRecords")
    @Expose
    private String [] AnalysisRecords;

    /**
    * 日志统计分析结果的列属性（UseNewAnalysis 为 true 时生效）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Columns")
    @Expose
    private ClsColumn [] Columns;

    /**
    * 本次统计分析使用的采样率
    */
    @SerializedName("SamplingRate")
    @Expose
    private Float SamplingRate;

    /**
    * 多日志主题检索时，各日志主题的基本信息
    */
    @SerializedName("Topics")
    @Expose
    private ClsSearchLogTopics Topics;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 透传本次接口返回的 Context 值 
     * @return Context 透传本次接口返回的 Context 值
     */
    public String getContext() {
        return this.Context;
    }

    /**
     * Set 透传本次接口返回的 Context 值
     * @param Context 透传本次接口返回的 Context 值
     */
    public void setContext(String Context) {
        this.Context = Context;
    }

    /**
     * Get 符合检索条件的日志是否已全部返回 
     * @return ListOver 符合检索条件的日志是否已全部返回
     */
    public Boolean getListOver() {
        return this.ListOver;
    }

    /**
     * Set 符合检索条件的日志是否已全部返回
     * @param ListOver 符合检索条件的日志是否已全部返回
     */
    public void setListOver(Boolean ListOver) {
        this.ListOver = ListOver;
    }

    /**
     * Get 返回的是否为统计分析（SQL）结果 
     * @return Analysis 返回的是否为统计分析（SQL）结果
     */
    public Boolean getAnalysis() {
        return this.Analysis;
    }

    /**
     * Set 返回的是否为统计分析（SQL）结果
     * @param Analysis 返回的是否为统计分析（SQL）结果
     */
    public void setAnalysis(Boolean Analysis) {
        this.Analysis = Analysis;
    }

    /**
     * Get 匹配检索条件的原始日志
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Results 匹配检索条件的原始日志
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ClsLogInfo [] getResults() {
        return this.Results;
    }

    /**
     * Set 匹配检索条件的原始日志
注意：此字段可能返回 null，表示取不到有效值。
     * @param Results 匹配检索条件的原始日志
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResults(ClsLogInfo [] Results) {
        this.Results = Results;
    }

    /**
     * Get 日志统计分析结果的列名（UseNewAnalysis 为 false 时生效）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ColNames 日志统计分析结果的列名（UseNewAnalysis 为 false 时生效）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getColNames() {
        return this.ColNames;
    }

    /**
     * Set 日志统计分析结果的列名（UseNewAnalysis 为 false 时生效）
注意：此字段可能返回 null，表示取不到有效值。
     * @param ColNames 日志统计分析结果的列名（UseNewAnalysis 为 false 时生效）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setColNames(String [] ColNames) {
        this.ColNames = ColNames;
    }

    /**
     * Get 日志统计分析结果（UseNewAnalysis 为 false 时生效）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AnalysisResults 日志统计分析结果（UseNewAnalysis 为 false 时生效）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ClsLogItems [] getAnalysisResults() {
        return this.AnalysisResults;
    }

    /**
     * Set 日志统计分析结果（UseNewAnalysis 为 false 时生效）
注意：此字段可能返回 null，表示取不到有效值。
     * @param AnalysisResults 日志统计分析结果（UseNewAnalysis 为 false 时生效）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAnalysisResults(ClsLogItems [] AnalysisResults) {
        this.AnalysisResults = AnalysisResults;
    }

    /**
     * Get 日志统计分析结果（UseNewAnalysis 为 true 时生效）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AnalysisRecords 日志统计分析结果（UseNewAnalysis 为 true 时生效）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getAnalysisRecords() {
        return this.AnalysisRecords;
    }

    /**
     * Set 日志统计分析结果（UseNewAnalysis 为 true 时生效）
注意：此字段可能返回 null，表示取不到有效值。
     * @param AnalysisRecords 日志统计分析结果（UseNewAnalysis 为 true 时生效）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAnalysisRecords(String [] AnalysisRecords) {
        this.AnalysisRecords = AnalysisRecords;
    }

    /**
     * Get 日志统计分析结果的列属性（UseNewAnalysis 为 true 时生效）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Columns 日志统计分析结果的列属性（UseNewAnalysis 为 true 时生效）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ClsColumn [] getColumns() {
        return this.Columns;
    }

    /**
     * Set 日志统计分析结果的列属性（UseNewAnalysis 为 true 时生效）
注意：此字段可能返回 null，表示取不到有效值。
     * @param Columns 日志统计分析结果的列属性（UseNewAnalysis 为 true 时生效）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setColumns(ClsColumn [] Columns) {
        this.Columns = Columns;
    }

    /**
     * Get 本次统计分析使用的采样率 
     * @return SamplingRate 本次统计分析使用的采样率
     */
    public Float getSamplingRate() {
        return this.SamplingRate;
    }

    /**
     * Set 本次统计分析使用的采样率
     * @param SamplingRate 本次统计分析使用的采样率
     */
    public void setSamplingRate(Float SamplingRate) {
        this.SamplingRate = SamplingRate;
    }

    /**
     * Get 多日志主题检索时，各日志主题的基本信息 
     * @return Topics 多日志主题检索时，各日志主题的基本信息
     */
    public ClsSearchLogTopics getTopics() {
        return this.Topics;
    }

    /**
     * Set 多日志主题检索时，各日志主题的基本信息
     * @param Topics 多日志主题检索时，各日志主题的基本信息
     */
    public void setTopics(ClsSearchLogTopics Topics) {
        this.Topics = Topics;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DescribeCrossAccountLogsResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCrossAccountLogsResponse(DescribeCrossAccountLogsResponse source) {
        if (source.Context != null) {
            this.Context = new String(source.Context);
        }
        if (source.ListOver != null) {
            this.ListOver = new Boolean(source.ListOver);
        }
        if (source.Analysis != null) {
            this.Analysis = new Boolean(source.Analysis);
        }
        if (source.Results != null) {
            this.Results = new ClsLogInfo[source.Results.length];
            for (int i = 0; i < source.Results.length; i++) {
                this.Results[i] = new ClsLogInfo(source.Results[i]);
            }
        }
        if (source.ColNames != null) {
            this.ColNames = new String[source.ColNames.length];
            for (int i = 0; i < source.ColNames.length; i++) {
                this.ColNames[i] = new String(source.ColNames[i]);
            }
        }
        if (source.AnalysisResults != null) {
            this.AnalysisResults = new ClsLogItems[source.AnalysisResults.length];
            for (int i = 0; i < source.AnalysisResults.length; i++) {
                this.AnalysisResults[i] = new ClsLogItems(source.AnalysisResults[i]);
            }
        }
        if (source.AnalysisRecords != null) {
            this.AnalysisRecords = new String[source.AnalysisRecords.length];
            for (int i = 0; i < source.AnalysisRecords.length; i++) {
                this.AnalysisRecords[i] = new String(source.AnalysisRecords[i]);
            }
        }
        if (source.Columns != null) {
            this.Columns = new ClsColumn[source.Columns.length];
            for (int i = 0; i < source.Columns.length; i++) {
                this.Columns[i] = new ClsColumn(source.Columns[i]);
            }
        }
        if (source.SamplingRate != null) {
            this.SamplingRate = new Float(source.SamplingRate);
        }
        if (source.Topics != null) {
            this.Topics = new ClsSearchLogTopics(source.Topics);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Context", this.Context);
        this.setParamSimple(map, prefix + "ListOver", this.ListOver);
        this.setParamSimple(map, prefix + "Analysis", this.Analysis);
        this.setParamArrayObj(map, prefix + "Results.", this.Results);
        this.setParamArraySimple(map, prefix + "ColNames.", this.ColNames);
        this.setParamArrayObj(map, prefix + "AnalysisResults.", this.AnalysisResults);
        this.setParamArraySimple(map, prefix + "AnalysisRecords.", this.AnalysisRecords);
        this.setParamArrayObj(map, prefix + "Columns.", this.Columns);
        this.setParamSimple(map, prefix + "SamplingRate", this.SamplingRate);
        this.setParamObj(map, prefix + "Topics.", this.Topics);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

