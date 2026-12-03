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

public class DescribeEvaluationJudgeTemplateContentResponse extends AbstractModel {

    /**
    * 打分模板内容
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
    * 相关联的模板信息
    */
    @SerializedName("RelatedTemplateInfos")
    @Expose
    private JudgeTemplateInfo [] RelatedTemplateInfos;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 打分模板内容 
     * @return Content 打分模板内容
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set 打分模板内容
     * @param Content 打分模板内容
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    /**
     * Get 相关联的模板信息 
     * @return RelatedTemplateInfos 相关联的模板信息
     */
    public JudgeTemplateInfo [] getRelatedTemplateInfos() {
        return this.RelatedTemplateInfos;
    }

    /**
     * Set 相关联的模板信息
     * @param RelatedTemplateInfos 相关联的模板信息
     */
    public void setRelatedTemplateInfos(JudgeTemplateInfo [] RelatedTemplateInfos) {
        this.RelatedTemplateInfos = RelatedTemplateInfos;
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

    public DescribeEvaluationJudgeTemplateContentResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeEvaluationJudgeTemplateContentResponse(DescribeEvaluationJudgeTemplateContentResponse source) {
        if (source.Content != null) {
            this.Content = new String(source.Content);
        }
        if (source.RelatedTemplateInfos != null) {
            this.RelatedTemplateInfos = new JudgeTemplateInfo[source.RelatedTemplateInfos.length];
            for (int i = 0; i < source.RelatedTemplateInfos.length; i++) {
                this.RelatedTemplateInfos[i] = new JudgeTemplateInfo(source.RelatedTemplateInfos[i]);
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
        this.setParamSimple(map, prefix + "Content", this.Content);
        this.setParamArrayObj(map, prefix + "RelatedTemplateInfos.", this.RelatedTemplateInfos);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

