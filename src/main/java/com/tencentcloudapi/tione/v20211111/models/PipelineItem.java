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

public class PipelineItem extends AbstractModel {

    /**
    * PREPROCESS 前处理     JUDGE_MODEL 裁判员模型
POSTPROCESS 后处理
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * （前处理/后处理的）脚本内容
    */
    @SerializedName("FileContent")
    @Expose
    private String FileContent;

    /**
    * 裁判模型配置
    */
    @SerializedName("JudgeModel")
    @Expose
    private JudgeModel JudgeModel;

    /**
    * 处理脚本模板ID
    */
    @SerializedName("TemplateId")
    @Expose
    private String TemplateId;

    /**
     * Get PREPROCESS 前处理     JUDGE_MODEL 裁判员模型
POSTPROCESS 后处理 
     * @return Type PREPROCESS 前处理     JUDGE_MODEL 裁判员模型
POSTPROCESS 后处理
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set PREPROCESS 前处理     JUDGE_MODEL 裁判员模型
POSTPROCESS 后处理
     * @param Type PREPROCESS 前处理     JUDGE_MODEL 裁判员模型
POSTPROCESS 后处理
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get （前处理/后处理的）脚本内容 
     * @return FileContent （前处理/后处理的）脚本内容
     */
    public String getFileContent() {
        return this.FileContent;
    }

    /**
     * Set （前处理/后处理的）脚本内容
     * @param FileContent （前处理/后处理的）脚本内容
     */
    public void setFileContent(String FileContent) {
        this.FileContent = FileContent;
    }

    /**
     * Get 裁判模型配置 
     * @return JudgeModel 裁判模型配置
     */
    public JudgeModel getJudgeModel() {
        return this.JudgeModel;
    }

    /**
     * Set 裁判模型配置
     * @param JudgeModel 裁判模型配置
     */
    public void setJudgeModel(JudgeModel JudgeModel) {
        this.JudgeModel = JudgeModel;
    }

    /**
     * Get 处理脚本模板ID 
     * @return TemplateId 处理脚本模板ID
     */
    public String getTemplateId() {
        return this.TemplateId;
    }

    /**
     * Set 处理脚本模板ID
     * @param TemplateId 处理脚本模板ID
     */
    public void setTemplateId(String TemplateId) {
        this.TemplateId = TemplateId;
    }

    public PipelineItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PipelineItem(PipelineItem source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.FileContent != null) {
            this.FileContent = new String(source.FileContent);
        }
        if (source.JudgeModel != null) {
            this.JudgeModel = new JudgeModel(source.JudgeModel);
        }
        if (source.TemplateId != null) {
            this.TemplateId = new String(source.TemplateId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "FileContent", this.FileContent);
        this.setParamObj(map, prefix + "JudgeModel.", this.JudgeModel);
        this.setParamSimple(map, prefix + "TemplateId", this.TemplateId);

    }
}

