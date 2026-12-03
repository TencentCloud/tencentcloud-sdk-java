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

public class DescribeEvaluationJudgeTemplateListResponse extends AbstractModel {

    /**
    * 内置打分模板信息
    */
    @SerializedName("BuiltInTemplates")
    @Expose
    private JudgeTemplateInfo [] BuiltInTemplates;

    /**
    * 用户打分模板信息
    */
    @SerializedName("UserTemplates")
    @Expose
    private JudgeTemplateInfo [] UserTemplates;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 内置打分模板信息 
     * @return BuiltInTemplates 内置打分模板信息
     */
    public JudgeTemplateInfo [] getBuiltInTemplates() {
        return this.BuiltInTemplates;
    }

    /**
     * Set 内置打分模板信息
     * @param BuiltInTemplates 内置打分模板信息
     */
    public void setBuiltInTemplates(JudgeTemplateInfo [] BuiltInTemplates) {
        this.BuiltInTemplates = BuiltInTemplates;
    }

    /**
     * Get 用户打分模板信息 
     * @return UserTemplates 用户打分模板信息
     */
    public JudgeTemplateInfo [] getUserTemplates() {
        return this.UserTemplates;
    }

    /**
     * Set 用户打分模板信息
     * @param UserTemplates 用户打分模板信息
     */
    public void setUserTemplates(JudgeTemplateInfo [] UserTemplates) {
        this.UserTemplates = UserTemplates;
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

    public DescribeEvaluationJudgeTemplateListResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeEvaluationJudgeTemplateListResponse(DescribeEvaluationJudgeTemplateListResponse source) {
        if (source.BuiltInTemplates != null) {
            this.BuiltInTemplates = new JudgeTemplateInfo[source.BuiltInTemplates.length];
            for (int i = 0; i < source.BuiltInTemplates.length; i++) {
                this.BuiltInTemplates[i] = new JudgeTemplateInfo(source.BuiltInTemplates[i]);
            }
        }
        if (source.UserTemplates != null) {
            this.UserTemplates = new JudgeTemplateInfo[source.UserTemplates.length];
            for (int i = 0; i < source.UserTemplates.length; i++) {
                this.UserTemplates[i] = new JudgeTemplateInfo(source.UserTemplates[i]);
            }
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "BuiltInTemplates.", this.BuiltInTemplates);
        this.setParamArrayObj(map, prefix + "UserTemplates.", this.UserTemplates);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

