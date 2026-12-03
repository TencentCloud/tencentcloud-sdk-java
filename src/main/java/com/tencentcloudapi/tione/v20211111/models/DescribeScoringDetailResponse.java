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

public class DescribeScoringDetailResponse extends AbstractModel {

    /**
    * TaskId
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * 用户请求时的过滤器
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Filters")
    @Expose
    private EvalFilter [] Filters;

    /**
    *  此刻各数据集的打分情况
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatasetProgress")
    @Expose
    private DatasetProgress [] DatasetProgress;

    /**
    * 返回的是第几条
    */
    @SerializedName("Index")
    @Expose
    private Long Index;

    /**
    * prompt、response和打分
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ScoreInfo")
    @Expose
    private ScoreInfo ScoreInfo;

    /**
    * Tip 提示
    */
    @SerializedName("Tip")
    @Expose
    private String Tip;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get TaskId 
     * @return TaskId TaskId
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set TaskId
     * @param TaskId TaskId
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get 用户请求时的过滤器
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Filters 用户请求时的过滤器
注意：此字段可能返回 null，表示取不到有效值。
     */
    public EvalFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set 用户请求时的过滤器
注意：此字段可能返回 null，表示取不到有效值。
     * @param Filters 用户请求时的过滤器
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFilters(EvalFilter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get  此刻各数据集的打分情况
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatasetProgress  此刻各数据集的打分情况
注意：此字段可能返回 null，表示取不到有效值。
     */
    public DatasetProgress [] getDatasetProgress() {
        return this.DatasetProgress;
    }

    /**
     * Set  此刻各数据集的打分情况
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatasetProgress  此刻各数据集的打分情况
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatasetProgress(DatasetProgress [] DatasetProgress) {
        this.DatasetProgress = DatasetProgress;
    }

    /**
     * Get 返回的是第几条 
     * @return Index 返回的是第几条
     */
    public Long getIndex() {
        return this.Index;
    }

    /**
     * Set 返回的是第几条
     * @param Index 返回的是第几条
     */
    public void setIndex(Long Index) {
        this.Index = Index;
    }

    /**
     * Get prompt、response和打分
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ScoreInfo prompt、response和打分
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ScoreInfo getScoreInfo() {
        return this.ScoreInfo;
    }

    /**
     * Set prompt、response和打分
注意：此字段可能返回 null，表示取不到有效值。
     * @param ScoreInfo prompt、response和打分
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setScoreInfo(ScoreInfo ScoreInfo) {
        this.ScoreInfo = ScoreInfo;
    }

    /**
     * Get Tip 提示 
     * @return Tip Tip 提示
     */
    public String getTip() {
        return this.Tip;
    }

    /**
     * Set Tip 提示
     * @param Tip Tip 提示
     */
    public void setTip(String Tip) {
        this.Tip = Tip;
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

    public DescribeScoringDetailResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeScoringDetailResponse(DescribeScoringDetailResponse source) {
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.Filters != null) {
            this.Filters = new EvalFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new EvalFilter(source.Filters[i]);
            }
        }
        if (source.DatasetProgress != null) {
            this.DatasetProgress = new DatasetProgress[source.DatasetProgress.length];
            for (int i = 0; i < source.DatasetProgress.length; i++) {
                this.DatasetProgress[i] = new DatasetProgress(source.DatasetProgress[i]);
            }
        }
        if (source.Index != null) {
            this.Index = new Long(source.Index);
        }
        if (source.ScoreInfo != null) {
            this.ScoreInfo = new ScoreInfo(source.ScoreInfo);
        }
        if (source.Tip != null) {
            this.Tip = new String(source.Tip);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamArrayObj(map, prefix + "DatasetProgress.", this.DatasetProgress);
        this.setParamSimple(map, prefix + "Index", this.Index);
        this.setParamObj(map, prefix + "ScoreInfo.", this.ScoreInfo);
        this.setParamSimple(map, prefix + "Tip", this.Tip);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

