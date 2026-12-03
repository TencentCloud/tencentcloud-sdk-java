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

public class DescribeJudgedDatumResponse extends AbstractModel {

    /**
    * <p>数据类型</p><ul><li>BUILT_IN_OBJDS: 内置客观评测集：返回BuiltInEvaluationDatasetItem字段</li><li>USER: 用户评测集：返回Data字段</li></ul>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>在框1的“数据预览”里，按需求展示成：role为user的列表元素<br><pre><code>    [role:user] 1+1=?    [role:user] 1+2=?</code></pre></p><p>在框2里，展示每个字段，并且messages不做过滤，格式类似框1</p>
    */
    @SerializedName("Data")
    @Expose
    private String Data;

    /**
    * <p>内置评测集数据</p>
    */
    @SerializedName("BuiltInEvaluationDatasetItem")
    @Expose
    private BuiltInEvaluationDatasetItem BuiltInEvaluationDatasetItem;

    /**
    * <p>本数据集最多包含多少条数据（后续传入的 DatumIndex 需要小于等于该值）</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>失败条数</p>
    */
    @SerializedName("FailedCount")
    @Expose
    private Long FailedCount;

    /**
    * <p>该条数据实际为第几条数据，用于进一步请求打分详情</p>
    */
    @SerializedName("DatumIndex")
    @Expose
    private Long DatumIndex;

    /**
    * <p>评测指标分数范围筛选条件</p>
    */
    @SerializedName("MetricScoreRangeList")
    @Expose
    private MetricScoreRange [] MetricScoreRangeList;

    /**
    * <p>分数范围过滤后的数据总数</p>
    */
    @SerializedName("FilteredTotalCount")
    @Expose
    private Long FilteredTotalCount;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>数据类型</p><ul><li>BUILT_IN_OBJDS: 内置客观评测集：返回BuiltInEvaluationDatasetItem字段</li><li>USER: 用户评测集：返回Data字段</li></ul> 
     * @return Type <p>数据类型</p><ul><li>BUILT_IN_OBJDS: 内置客观评测集：返回BuiltInEvaluationDatasetItem字段</li><li>USER: 用户评测集：返回Data字段</li></ul>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>数据类型</p><ul><li>BUILT_IN_OBJDS: 内置客观评测集：返回BuiltInEvaluationDatasetItem字段</li><li>USER: 用户评测集：返回Data字段</li></ul>
     * @param Type <p>数据类型</p><ul><li>BUILT_IN_OBJDS: 内置客观评测集：返回BuiltInEvaluationDatasetItem字段</li><li>USER: 用户评测集：返回Data字段</li></ul>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>在框1的“数据预览”里，按需求展示成：role为user的列表元素<br><pre><code>    [role:user] 1+1=?    [role:user] 1+2=?</code></pre></p><p>在框2里，展示每个字段，并且messages不做过滤，格式类似框1</p> 
     * @return Data <p>在框1的“数据预览”里，按需求展示成：role为user的列表元素<br><pre><code>    [role:user] 1+1=?    [role:user] 1+2=?</code></pre></p><p>在框2里，展示每个字段，并且messages不做过滤，格式类似框1</p>
     */
    public String getData() {
        return this.Data;
    }

    /**
     * Set <p>在框1的“数据预览”里，按需求展示成：role为user的列表元素<br><pre><code>    [role:user] 1+1=?    [role:user] 1+2=?</code></pre></p><p>在框2里，展示每个字段，并且messages不做过滤，格式类似框1</p>
     * @param Data <p>在框1的“数据预览”里，按需求展示成：role为user的列表元素<br><pre><code>    [role:user] 1+1=?    [role:user] 1+2=?</code></pre></p><p>在框2里，展示每个字段，并且messages不做过滤，格式类似框1</p>
     */
    public void setData(String Data) {
        this.Data = Data;
    }

    /**
     * Get <p>内置评测集数据</p> 
     * @return BuiltInEvaluationDatasetItem <p>内置评测集数据</p>
     */
    public BuiltInEvaluationDatasetItem getBuiltInEvaluationDatasetItem() {
        return this.BuiltInEvaluationDatasetItem;
    }

    /**
     * Set <p>内置评测集数据</p>
     * @param BuiltInEvaluationDatasetItem <p>内置评测集数据</p>
     */
    public void setBuiltInEvaluationDatasetItem(BuiltInEvaluationDatasetItem BuiltInEvaluationDatasetItem) {
        this.BuiltInEvaluationDatasetItem = BuiltInEvaluationDatasetItem;
    }

    /**
     * Get <p>本数据集最多包含多少条数据（后续传入的 DatumIndex 需要小于等于该值）</p> 
     * @return TotalCount <p>本数据集最多包含多少条数据（后续传入的 DatumIndex 需要小于等于该值）</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>本数据集最多包含多少条数据（后续传入的 DatumIndex 需要小于等于该值）</p>
     * @param TotalCount <p>本数据集最多包含多少条数据（后续传入的 DatumIndex 需要小于等于该值）</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>失败条数</p> 
     * @return FailedCount <p>失败条数</p>
     */
    public Long getFailedCount() {
        return this.FailedCount;
    }

    /**
     * Set <p>失败条数</p>
     * @param FailedCount <p>失败条数</p>
     */
    public void setFailedCount(Long FailedCount) {
        this.FailedCount = FailedCount;
    }

    /**
     * Get <p>该条数据实际为第几条数据，用于进一步请求打分详情</p> 
     * @return DatumIndex <p>该条数据实际为第几条数据，用于进一步请求打分详情</p>
     */
    public Long getDatumIndex() {
        return this.DatumIndex;
    }

    /**
     * Set <p>该条数据实际为第几条数据，用于进一步请求打分详情</p>
     * @param DatumIndex <p>该条数据实际为第几条数据，用于进一步请求打分详情</p>
     */
    public void setDatumIndex(Long DatumIndex) {
        this.DatumIndex = DatumIndex;
    }

    /**
     * Get <p>评测指标分数范围筛选条件</p> 
     * @return MetricScoreRangeList <p>评测指标分数范围筛选条件</p>
     */
    public MetricScoreRange [] getMetricScoreRangeList() {
        return this.MetricScoreRangeList;
    }

    /**
     * Set <p>评测指标分数范围筛选条件</p>
     * @param MetricScoreRangeList <p>评测指标分数范围筛选条件</p>
     */
    public void setMetricScoreRangeList(MetricScoreRange [] MetricScoreRangeList) {
        this.MetricScoreRangeList = MetricScoreRangeList;
    }

    /**
     * Get <p>分数范围过滤后的数据总数</p> 
     * @return FilteredTotalCount <p>分数范围过滤后的数据总数</p>
     */
    public Long getFilteredTotalCount() {
        return this.FilteredTotalCount;
    }

    /**
     * Set <p>分数范围过滤后的数据总数</p>
     * @param FilteredTotalCount <p>分数范围过滤后的数据总数</p>
     */
    public void setFilteredTotalCount(Long FilteredTotalCount) {
        this.FilteredTotalCount = FilteredTotalCount;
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

    public DescribeJudgedDatumResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeJudgedDatumResponse(DescribeJudgedDatumResponse source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Data != null) {
            this.Data = new String(source.Data);
        }
        if (source.BuiltInEvaluationDatasetItem != null) {
            this.BuiltInEvaluationDatasetItem = new BuiltInEvaluationDatasetItem(source.BuiltInEvaluationDatasetItem);
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.FailedCount != null) {
            this.FailedCount = new Long(source.FailedCount);
        }
        if (source.DatumIndex != null) {
            this.DatumIndex = new Long(source.DatumIndex);
        }
        if (source.MetricScoreRangeList != null) {
            this.MetricScoreRangeList = new MetricScoreRange[source.MetricScoreRangeList.length];
            for (int i = 0; i < source.MetricScoreRangeList.length; i++) {
                this.MetricScoreRangeList[i] = new MetricScoreRange(source.MetricScoreRangeList[i]);
            }
        }
        if (source.FilteredTotalCount != null) {
            this.FilteredTotalCount = new Long(source.FilteredTotalCount);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Data", this.Data);
        this.setParamObj(map, prefix + "BuiltInEvaluationDatasetItem.", this.BuiltInEvaluationDatasetItem);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "FailedCount", this.FailedCount);
        this.setParamSimple(map, prefix + "DatumIndex", this.DatumIndex);
        this.setParamArrayObj(map, prefix + "MetricScoreRangeList.", this.MetricScoreRangeList);
        this.setParamSimple(map, prefix + "FilteredTotalCount", this.FilteredTotalCount);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

