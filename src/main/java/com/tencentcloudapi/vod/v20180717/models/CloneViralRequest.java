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
package com.tencentcloudapi.vod.v20180717.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CloneViralRequest extends AbstractModel {

    /**
    * <p><b>点播<a href="/document/product/266/14574">应用</a> ID。从2023年12月25日起开通点播的客户，如访问点播应用中的资源（无论是默认应用还是新创建的应用），必须将该字段填写为应用 ID。</b></p>
    */
    @SerializedName("SubAppId")
    @Expose
    private Long SubAppId;

    /**
    * <p>参考视频，有且只能有一个。</p>
    */
    @SerializedName("FileInfos")
    @Expose
    private CloneViralInputFileInfo [] FileInfos;

    /**
    * <p>生成模式。</p><p>枚举值：</p><ul><li>script： 脚本级爆款复刻。</li><li>motion： 动作级爆款复刻。</li></ul><p>默认值：script</p>
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * <p>产品信息。当生成模式 为 script 和 motion 时必填。</p>
    */
    @SerializedName("Product")
    @Expose
    private CloneViralProduct Product;

    /**
    * <p>内容/风格相关参数。</p>
    */
    @SerializedName("Content")
    @Expose
    private CloneViralContent Content;

    /**
    * <p>模特形象相关参数。</p>
    */
    @SerializedName("Persona")
    @Expose
    private CloneViralPersona Persona;

    /**
    * <p>其他参考素材（如背景、服装）。</p>
    */
    @SerializedName("Reference")
    @Expose
    private CloneViralReference Reference;

    /**
    * <p>输出配置信息。</p>
    */
    @SerializedName("OutputConfig")
    @Expose
    private CloneViralOutputConfig OutputConfig;

    /**
    * <p>用于去重的识别码，如果三天内曾有过相同的识别码的请求，则本次的请求会返回错误。最长 50 个字符，不带或者带空字符串表示不做去重。</p>
    */
    @SerializedName("SessionId")
    @Expose
    private String SessionId;

    /**
    * <p>来源上下文，用于透传用户请求信息，音画质重生完成回调将返回该字段值，最长 1000 个字符。</p>
    */
    @SerializedName("SessionContext")
    @Expose
    private String SessionContext;

    /**
    * <p>任务的优先级，数值越大优先级越高，取值范围是 -10 到 10，不填代表 0。</p>
    */
    @SerializedName("TasksPriority")
    @Expose
    private Long TasksPriority;

    /**
    * <p>保留字段，特殊用途时使用。</p>
    */
    @SerializedName("ExtInfo")
    @Expose
    private String ExtInfo;

    /**
     * Get <p><b>点播<a href="/document/product/266/14574">应用</a> ID。从2023年12月25日起开通点播的客户，如访问点播应用中的资源（无论是默认应用还是新创建的应用），必须将该字段填写为应用 ID。</b></p> 
     * @return SubAppId <p><b>点播<a href="/document/product/266/14574">应用</a> ID。从2023年12月25日起开通点播的客户，如访问点播应用中的资源（无论是默认应用还是新创建的应用），必须将该字段填写为应用 ID。</b></p>
     */
    public Long getSubAppId() {
        return this.SubAppId;
    }

    /**
     * Set <p><b>点播<a href="/document/product/266/14574">应用</a> ID。从2023年12月25日起开通点播的客户，如访问点播应用中的资源（无论是默认应用还是新创建的应用），必须将该字段填写为应用 ID。</b></p>
     * @param SubAppId <p><b>点播<a href="/document/product/266/14574">应用</a> ID。从2023年12月25日起开通点播的客户，如访问点播应用中的资源（无论是默认应用还是新创建的应用），必须将该字段填写为应用 ID。</b></p>
     */
    public void setSubAppId(Long SubAppId) {
        this.SubAppId = SubAppId;
    }

    /**
     * Get <p>参考视频，有且只能有一个。</p> 
     * @return FileInfos <p>参考视频，有且只能有一个。</p>
     */
    public CloneViralInputFileInfo [] getFileInfos() {
        return this.FileInfos;
    }

    /**
     * Set <p>参考视频，有且只能有一个。</p>
     * @param FileInfos <p>参考视频，有且只能有一个。</p>
     */
    public void setFileInfos(CloneViralInputFileInfo [] FileInfos) {
        this.FileInfos = FileInfos;
    }

    /**
     * Get <p>生成模式。</p><p>枚举值：</p><ul><li>script： 脚本级爆款复刻。</li><li>motion： 动作级爆款复刻。</li></ul><p>默认值：script</p> 
     * @return Mode <p>生成模式。</p><p>枚举值：</p><ul><li>script： 脚本级爆款复刻。</li><li>motion： 动作级爆款复刻。</li></ul><p>默认值：script</p>
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set <p>生成模式。</p><p>枚举值：</p><ul><li>script： 脚本级爆款复刻。</li><li>motion： 动作级爆款复刻。</li></ul><p>默认值：script</p>
     * @param Mode <p>生成模式。</p><p>枚举值：</p><ul><li>script： 脚本级爆款复刻。</li><li>motion： 动作级爆款复刻。</li></ul><p>默认值：script</p>
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>产品信息。当生成模式 为 script 和 motion 时必填。</p> 
     * @return Product <p>产品信息。当生成模式 为 script 和 motion 时必填。</p>
     */
    public CloneViralProduct getProduct() {
        return this.Product;
    }

    /**
     * Set <p>产品信息。当生成模式 为 script 和 motion 时必填。</p>
     * @param Product <p>产品信息。当生成模式 为 script 和 motion 时必填。</p>
     */
    public void setProduct(CloneViralProduct Product) {
        this.Product = Product;
    }

    /**
     * Get <p>内容/风格相关参数。</p> 
     * @return Content <p>内容/风格相关参数。</p>
     */
    public CloneViralContent getContent() {
        return this.Content;
    }

    /**
     * Set <p>内容/风格相关参数。</p>
     * @param Content <p>内容/风格相关参数。</p>
     */
    public void setContent(CloneViralContent Content) {
        this.Content = Content;
    }

    /**
     * Get <p>模特形象相关参数。</p> 
     * @return Persona <p>模特形象相关参数。</p>
     */
    public CloneViralPersona getPersona() {
        return this.Persona;
    }

    /**
     * Set <p>模特形象相关参数。</p>
     * @param Persona <p>模特形象相关参数。</p>
     */
    public void setPersona(CloneViralPersona Persona) {
        this.Persona = Persona;
    }

    /**
     * Get <p>其他参考素材（如背景、服装）。</p> 
     * @return Reference <p>其他参考素材（如背景、服装）。</p>
     */
    public CloneViralReference getReference() {
        return this.Reference;
    }

    /**
     * Set <p>其他参考素材（如背景、服装）。</p>
     * @param Reference <p>其他参考素材（如背景、服装）。</p>
     */
    public void setReference(CloneViralReference Reference) {
        this.Reference = Reference;
    }

    /**
     * Get <p>输出配置信息。</p> 
     * @return OutputConfig <p>输出配置信息。</p>
     */
    public CloneViralOutputConfig getOutputConfig() {
        return this.OutputConfig;
    }

    /**
     * Set <p>输出配置信息。</p>
     * @param OutputConfig <p>输出配置信息。</p>
     */
    public void setOutputConfig(CloneViralOutputConfig OutputConfig) {
        this.OutputConfig = OutputConfig;
    }

    /**
     * Get <p>用于去重的识别码，如果三天内曾有过相同的识别码的请求，则本次的请求会返回错误。最长 50 个字符，不带或者带空字符串表示不做去重。</p> 
     * @return SessionId <p>用于去重的识别码，如果三天内曾有过相同的识别码的请求，则本次的请求会返回错误。最长 50 个字符，不带或者带空字符串表示不做去重。</p>
     */
    public String getSessionId() {
        return this.SessionId;
    }

    /**
     * Set <p>用于去重的识别码，如果三天内曾有过相同的识别码的请求，则本次的请求会返回错误。最长 50 个字符，不带或者带空字符串表示不做去重。</p>
     * @param SessionId <p>用于去重的识别码，如果三天内曾有过相同的识别码的请求，则本次的请求会返回错误。最长 50 个字符，不带或者带空字符串表示不做去重。</p>
     */
    public void setSessionId(String SessionId) {
        this.SessionId = SessionId;
    }

    /**
     * Get <p>来源上下文，用于透传用户请求信息，音画质重生完成回调将返回该字段值，最长 1000 个字符。</p> 
     * @return SessionContext <p>来源上下文，用于透传用户请求信息，音画质重生完成回调将返回该字段值，最长 1000 个字符。</p>
     */
    public String getSessionContext() {
        return this.SessionContext;
    }

    /**
     * Set <p>来源上下文，用于透传用户请求信息，音画质重生完成回调将返回该字段值，最长 1000 个字符。</p>
     * @param SessionContext <p>来源上下文，用于透传用户请求信息，音画质重生完成回调将返回该字段值，最长 1000 个字符。</p>
     */
    public void setSessionContext(String SessionContext) {
        this.SessionContext = SessionContext;
    }

    /**
     * Get <p>任务的优先级，数值越大优先级越高，取值范围是 -10 到 10，不填代表 0。</p> 
     * @return TasksPriority <p>任务的优先级，数值越大优先级越高，取值范围是 -10 到 10，不填代表 0。</p>
     */
    public Long getTasksPriority() {
        return this.TasksPriority;
    }

    /**
     * Set <p>任务的优先级，数值越大优先级越高，取值范围是 -10 到 10，不填代表 0。</p>
     * @param TasksPriority <p>任务的优先级，数值越大优先级越高，取值范围是 -10 到 10，不填代表 0。</p>
     */
    public void setTasksPriority(Long TasksPriority) {
        this.TasksPriority = TasksPriority;
    }

    /**
     * Get <p>保留字段，特殊用途时使用。</p> 
     * @return ExtInfo <p>保留字段，特殊用途时使用。</p>
     */
    public String getExtInfo() {
        return this.ExtInfo;
    }

    /**
     * Set <p>保留字段，特殊用途时使用。</p>
     * @param ExtInfo <p>保留字段，特殊用途时使用。</p>
     */
    public void setExtInfo(String ExtInfo) {
        this.ExtInfo = ExtInfo;
    }

    public CloneViralRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloneViralRequest(CloneViralRequest source) {
        if (source.SubAppId != null) {
            this.SubAppId = new Long(source.SubAppId);
        }
        if (source.FileInfos != null) {
            this.FileInfos = new CloneViralInputFileInfo[source.FileInfos.length];
            for (int i = 0; i < source.FileInfos.length; i++) {
                this.FileInfos[i] = new CloneViralInputFileInfo(source.FileInfos[i]);
            }
        }
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.Product != null) {
            this.Product = new CloneViralProduct(source.Product);
        }
        if (source.Content != null) {
            this.Content = new CloneViralContent(source.Content);
        }
        if (source.Persona != null) {
            this.Persona = new CloneViralPersona(source.Persona);
        }
        if (source.Reference != null) {
            this.Reference = new CloneViralReference(source.Reference);
        }
        if (source.OutputConfig != null) {
            this.OutputConfig = new CloneViralOutputConfig(source.OutputConfig);
        }
        if (source.SessionId != null) {
            this.SessionId = new String(source.SessionId);
        }
        if (source.SessionContext != null) {
            this.SessionContext = new String(source.SessionContext);
        }
        if (source.TasksPriority != null) {
            this.TasksPriority = new Long(source.TasksPriority);
        }
        if (source.ExtInfo != null) {
            this.ExtInfo = new String(source.ExtInfo);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SubAppId", this.SubAppId);
        this.setParamArrayObj(map, prefix + "FileInfos.", this.FileInfos);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamObj(map, prefix + "Product.", this.Product);
        this.setParamObj(map, prefix + "Content.", this.Content);
        this.setParamObj(map, prefix + "Persona.", this.Persona);
        this.setParamObj(map, prefix + "Reference.", this.Reference);
        this.setParamObj(map, prefix + "OutputConfig.", this.OutputConfig);
        this.setParamSimple(map, prefix + "SessionId", this.SessionId);
        this.setParamSimple(map, prefix + "SessionContext", this.SessionContext);
        this.setParamSimple(map, prefix + "TasksPriority", this.TasksPriority);
        this.setParamSimple(map, prefix + "ExtInfo", this.ExtInfo);

    }
}

