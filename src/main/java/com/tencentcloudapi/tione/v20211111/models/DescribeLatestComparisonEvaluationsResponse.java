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

public class DescribeLatestComparisonEvaluationsResponse extends AbstractModel {

    /**
    * 所选的客观评测列表
    */
    @SerializedName("ObjectiveEvaluations")
    @Expose
    private ObjectiveEvaluation [] ObjectiveEvaluations;

    /**
    * 所选的主观评测列表
    */
    @SerializedName("SubjectiveEvaluations")
    @Expose
    private SubjectiveEvaluation [] SubjectiveEvaluations;

    /**
    * 保存的聚合指标页面信息
    */
    @SerializedName("SavedSpec")
    @Expose
    private String SavedSpec;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 所选的客观评测列表 
     * @return ObjectiveEvaluations 所选的客观评测列表
     */
    public ObjectiveEvaluation [] getObjectiveEvaluations() {
        return this.ObjectiveEvaluations;
    }

    /**
     * Set 所选的客观评测列表
     * @param ObjectiveEvaluations 所选的客观评测列表
     */
    public void setObjectiveEvaluations(ObjectiveEvaluation [] ObjectiveEvaluations) {
        this.ObjectiveEvaluations = ObjectiveEvaluations;
    }

    /**
     * Get 所选的主观评测列表 
     * @return SubjectiveEvaluations 所选的主观评测列表
     */
    public SubjectiveEvaluation [] getSubjectiveEvaluations() {
        return this.SubjectiveEvaluations;
    }

    /**
     * Set 所选的主观评测列表
     * @param SubjectiveEvaluations 所选的主观评测列表
     */
    public void setSubjectiveEvaluations(SubjectiveEvaluation [] SubjectiveEvaluations) {
        this.SubjectiveEvaluations = SubjectiveEvaluations;
    }

    /**
     * Get 保存的聚合指标页面信息 
     * @return SavedSpec 保存的聚合指标页面信息
     */
    public String getSavedSpec() {
        return this.SavedSpec;
    }

    /**
     * Set 保存的聚合指标页面信息
     * @param SavedSpec 保存的聚合指标页面信息
     */
    public void setSavedSpec(String SavedSpec) {
        this.SavedSpec = SavedSpec;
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

    public DescribeLatestComparisonEvaluationsResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeLatestComparisonEvaluationsResponse(DescribeLatestComparisonEvaluationsResponse source) {
        if (source.ObjectiveEvaluations != null) {
            this.ObjectiveEvaluations = new ObjectiveEvaluation[source.ObjectiveEvaluations.length];
            for (int i = 0; i < source.ObjectiveEvaluations.length; i++) {
                this.ObjectiveEvaluations[i] = new ObjectiveEvaluation(source.ObjectiveEvaluations[i]);
            }
        }
        if (source.SubjectiveEvaluations != null) {
            this.SubjectiveEvaluations = new SubjectiveEvaluation[source.SubjectiveEvaluations.length];
            for (int i = 0; i < source.SubjectiveEvaluations.length; i++) {
                this.SubjectiveEvaluations[i] = new SubjectiveEvaluation(source.SubjectiveEvaluations[i]);
            }
        }
        if (source.SavedSpec != null) {
            this.SavedSpec = new String(source.SavedSpec);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "ObjectiveEvaluations.", this.ObjectiveEvaluations);
        this.setParamArrayObj(map, prefix + "SubjectiveEvaluations.", this.SubjectiveEvaluations);
        this.setParamSimple(map, prefix + "SavedSpec", this.SavedSpec);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

