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

public class PipelineItemResult extends AbstractModel {

    /**
    * Type 步骤类型
- PREPROCESS： 前处理
- JUDGE_MODEL：裁判模型打分
- POSTPROCESS：后处理
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * 前处理详情
    */
    @SerializedName("PreProcessDetail")
    @Expose
    private PreProcessDetail PreProcessDetail;

    /**
    * 裁判模型打分详情
    */
    @SerializedName("JudgeModelDetail")
    @Expose
    private JudgeModelDetail JudgeModelDetail;

    /**
    * 后处理详情
    */
    @SerializedName("PostProcessDetail")
    @Expose
    private PostProcessDetail PostProcessDetail;

    /**
    * 该结果是否是平台默认添加的步骤而产生的
    */
    @SerializedName("IsDefault")
    @Expose
    private Boolean IsDefault;

    /**
     * Get Type 步骤类型
- PREPROCESS： 前处理
- JUDGE_MODEL：裁判模型打分
- POSTPROCESS：后处理 
     * @return Type Type 步骤类型
- PREPROCESS： 前处理
- JUDGE_MODEL：裁判模型打分
- POSTPROCESS：后处理
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set Type 步骤类型
- PREPROCESS： 前处理
- JUDGE_MODEL：裁判模型打分
- POSTPROCESS：后处理
     * @param Type Type 步骤类型
- PREPROCESS： 前处理
- JUDGE_MODEL：裁判模型打分
- POSTPROCESS：后处理
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get 前处理详情 
     * @return PreProcessDetail 前处理详情
     */
    public PreProcessDetail getPreProcessDetail() {
        return this.PreProcessDetail;
    }

    /**
     * Set 前处理详情
     * @param PreProcessDetail 前处理详情
     */
    public void setPreProcessDetail(PreProcessDetail PreProcessDetail) {
        this.PreProcessDetail = PreProcessDetail;
    }

    /**
     * Get 裁判模型打分详情 
     * @return JudgeModelDetail 裁判模型打分详情
     */
    public JudgeModelDetail getJudgeModelDetail() {
        return this.JudgeModelDetail;
    }

    /**
     * Set 裁判模型打分详情
     * @param JudgeModelDetail 裁判模型打分详情
     */
    public void setJudgeModelDetail(JudgeModelDetail JudgeModelDetail) {
        this.JudgeModelDetail = JudgeModelDetail;
    }

    /**
     * Get 后处理详情 
     * @return PostProcessDetail 后处理详情
     */
    public PostProcessDetail getPostProcessDetail() {
        return this.PostProcessDetail;
    }

    /**
     * Set 后处理详情
     * @param PostProcessDetail 后处理详情
     */
    public void setPostProcessDetail(PostProcessDetail PostProcessDetail) {
        this.PostProcessDetail = PostProcessDetail;
    }

    /**
     * Get 该结果是否是平台默认添加的步骤而产生的 
     * @return IsDefault 该结果是否是平台默认添加的步骤而产生的
     */
    public Boolean getIsDefault() {
        return this.IsDefault;
    }

    /**
     * Set 该结果是否是平台默认添加的步骤而产生的
     * @param IsDefault 该结果是否是平台默认添加的步骤而产生的
     */
    public void setIsDefault(Boolean IsDefault) {
        this.IsDefault = IsDefault;
    }

    public PipelineItemResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PipelineItemResult(PipelineItemResult source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.PreProcessDetail != null) {
            this.PreProcessDetail = new PreProcessDetail(source.PreProcessDetail);
        }
        if (source.JudgeModelDetail != null) {
            this.JudgeModelDetail = new JudgeModelDetail(source.JudgeModelDetail);
        }
        if (source.PostProcessDetail != null) {
            this.PostProcessDetail = new PostProcessDetail(source.PostProcessDetail);
        }
        if (source.IsDefault != null) {
            this.IsDefault = new Boolean(source.IsDefault);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamObj(map, prefix + "PreProcessDetail.", this.PreProcessDetail);
        this.setParamObj(map, prefix + "JudgeModelDetail.", this.JudgeModelDetail);
        this.setParamObj(map, prefix + "PostProcessDetail.", this.PostProcessDetail);
        this.setParamSimple(map, prefix + "IsDefault", this.IsDefault);

    }
}

