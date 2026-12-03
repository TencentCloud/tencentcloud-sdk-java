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

public class JudgeModel extends AbstractModel {

    /**
    * 裁判模型名
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 裁判模型API来源：
MS：在线服务
URL：第三方URL
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
    * 在线服务调用信息
    */
    @SerializedName("ModelServiceAPIInfo")
    @Expose
    private ModelServiceAPIInfo ModelServiceAPIInfo;

    /**
    * 第三方URL调用信息
    */
    @SerializedName("ThirdPartyAPIInfo")
    @Expose
    private ThirdPartyAPIInfo ThirdPartyAPIInfo;

    /**
    * 裁判模型的调用参数，JSON
    */
    @SerializedName("GenerationParams")
    @Expose
    private String GenerationParams;

    /**
    * 裁判模型打分模板内容
    */
    @SerializedName("JudgeTemplateContent")
    @Expose
    private String JudgeTemplateContent;

    /**
    * 调用裁判员模型的SystemPrompt
    */
    @SerializedName("SystemPrompt")
    @Expose
    private String SystemPrompt;

    /**
    * 如果用户从页面创建，本字段记录了打分模板是从哪个内置/自定义打分模板创建的
    */
    @SerializedName("TemplateId")
    @Expose
    private String TemplateId;

    /**
     * Get 裁判模型名 
     * @return Name 裁判模型名
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 裁判模型名
     * @param Name 裁判模型名
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 裁判模型API来源：
MS：在线服务
URL：第三方URL 
     * @return Source 裁判模型API来源：
MS：在线服务
URL：第三方URL
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set 裁判模型API来源：
MS：在线服务
URL：第三方URL
     * @param Source 裁判模型API来源：
MS：在线服务
URL：第三方URL
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    /**
     * Get 在线服务调用信息 
     * @return ModelServiceAPIInfo 在线服务调用信息
     */
    public ModelServiceAPIInfo getModelServiceAPIInfo() {
        return this.ModelServiceAPIInfo;
    }

    /**
     * Set 在线服务调用信息
     * @param ModelServiceAPIInfo 在线服务调用信息
     */
    public void setModelServiceAPIInfo(ModelServiceAPIInfo ModelServiceAPIInfo) {
        this.ModelServiceAPIInfo = ModelServiceAPIInfo;
    }

    /**
     * Get 第三方URL调用信息 
     * @return ThirdPartyAPIInfo 第三方URL调用信息
     */
    public ThirdPartyAPIInfo getThirdPartyAPIInfo() {
        return this.ThirdPartyAPIInfo;
    }

    /**
     * Set 第三方URL调用信息
     * @param ThirdPartyAPIInfo 第三方URL调用信息
     */
    public void setThirdPartyAPIInfo(ThirdPartyAPIInfo ThirdPartyAPIInfo) {
        this.ThirdPartyAPIInfo = ThirdPartyAPIInfo;
    }

    /**
     * Get 裁判模型的调用参数，JSON 
     * @return GenerationParams 裁判模型的调用参数，JSON
     */
    public String getGenerationParams() {
        return this.GenerationParams;
    }

    /**
     * Set 裁判模型的调用参数，JSON
     * @param GenerationParams 裁判模型的调用参数，JSON
     */
    public void setGenerationParams(String GenerationParams) {
        this.GenerationParams = GenerationParams;
    }

    /**
     * Get 裁判模型打分模板内容 
     * @return JudgeTemplateContent 裁判模型打分模板内容
     */
    public String getJudgeTemplateContent() {
        return this.JudgeTemplateContent;
    }

    /**
     * Set 裁判模型打分模板内容
     * @param JudgeTemplateContent 裁判模型打分模板内容
     */
    public void setJudgeTemplateContent(String JudgeTemplateContent) {
        this.JudgeTemplateContent = JudgeTemplateContent;
    }

    /**
     * Get 调用裁判员模型的SystemPrompt 
     * @return SystemPrompt 调用裁判员模型的SystemPrompt
     */
    public String getSystemPrompt() {
        return this.SystemPrompt;
    }

    /**
     * Set 调用裁判员模型的SystemPrompt
     * @param SystemPrompt 调用裁判员模型的SystemPrompt
     */
    public void setSystemPrompt(String SystemPrompt) {
        this.SystemPrompt = SystemPrompt;
    }

    /**
     * Get 如果用户从页面创建，本字段记录了打分模板是从哪个内置/自定义打分模板创建的 
     * @return TemplateId 如果用户从页面创建，本字段记录了打分模板是从哪个内置/自定义打分模板创建的
     */
    public String getTemplateId() {
        return this.TemplateId;
    }

    /**
     * Set 如果用户从页面创建，本字段记录了打分模板是从哪个内置/自定义打分模板创建的
     * @param TemplateId 如果用户从页面创建，本字段记录了打分模板是从哪个内置/自定义打分模板创建的
     */
    public void setTemplateId(String TemplateId) {
        this.TemplateId = TemplateId;
    }

    public JudgeModel() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public JudgeModel(JudgeModel source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
        if (source.ModelServiceAPIInfo != null) {
            this.ModelServiceAPIInfo = new ModelServiceAPIInfo(source.ModelServiceAPIInfo);
        }
        if (source.ThirdPartyAPIInfo != null) {
            this.ThirdPartyAPIInfo = new ThirdPartyAPIInfo(source.ThirdPartyAPIInfo);
        }
        if (source.GenerationParams != null) {
            this.GenerationParams = new String(source.GenerationParams);
        }
        if (source.JudgeTemplateContent != null) {
            this.JudgeTemplateContent = new String(source.JudgeTemplateContent);
        }
        if (source.SystemPrompt != null) {
            this.SystemPrompt = new String(source.SystemPrompt);
        }
        if (source.TemplateId != null) {
            this.TemplateId = new String(source.TemplateId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Source", this.Source);
        this.setParamObj(map, prefix + "ModelServiceAPIInfo.", this.ModelServiceAPIInfo);
        this.setParamObj(map, prefix + "ThirdPartyAPIInfo.", this.ThirdPartyAPIInfo);
        this.setParamSimple(map, prefix + "GenerationParams", this.GenerationParams);
        this.setParamSimple(map, prefix + "JudgeTemplateContent", this.JudgeTemplateContent);
        this.setParamSimple(map, prefix + "SystemPrompt", this.SystemPrompt);
        this.setParamSimple(map, prefix + "TemplateId", this.TemplateId);

    }
}

