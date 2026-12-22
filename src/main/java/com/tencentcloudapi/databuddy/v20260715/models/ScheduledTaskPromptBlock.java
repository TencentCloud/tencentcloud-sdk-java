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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ScheduledTaskPromptBlock extends AbstractModel {

    /**
    * 块类型：text / resource_link / image / resource（与对话 ChatDataClaw 一致；选表/选指标块暂不支持）
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * 文本内容（type=text 时必填非空）
    */
    @SerializedName("Text")
    @Expose
    private String Text;

    /**
    * 资源 URI（resource_link 块必填；为临时签名 URL，后端按 Name 与 Files 匹配转存稳定引用、执行时现签；纯外链原样存储，失效风险由调用方自担）
    */
    @SerializedName("Uri")
    @Expose
    private String Uri;

    /**
    * 资源名（原始文件名；resource_link/image 块与 Files.Name 匹配的关键键）
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 展示标题（可空）
    */
    @SerializedName("Title")
    @Expose
    private String Title;

    /**
    * MIME 类型
    */
    @SerializedName("MimeType")
    @Expose
    private String MimeType;

    /**
    * 前端 _meta 扁平结构的 JSON 字符串透传（含 base64 内嵌图片等；后端不解析、原样存储与回放）
    */
    @SerializedName("MetaJson")
    @Expose
    private String MetaJson;

    /**
    * <p>选表块服务端字段：Catalog 来源（仅 uri=databuddy://table/... 有意义；仅供后端绑定分析空间，不透传 ACP）</p>
    */
    @SerializedName("CatalogSource")
    @Expose
    private String CatalogSource;

    /**
    * <p>选表块服务端字段：直连数据源连接 ID（与 CatalogSource 配套；仅供后端绑定分析空间，不透传 ACP）</p>
    */
    @SerializedName("ConnectionId")
    @Expose
    private String ConnectionId;

    /**
    * <p>选指标块服务端字段：指标模型 ID（非表 uri 的 resource_link 块；仅供后端写入分析空间，不透传 ACP）</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
     * Get 块类型：text / resource_link / image / resource（与对话 ChatDataClaw 一致；选表/选指标块暂不支持） 
     * @return Type 块类型：text / resource_link / image / resource（与对话 ChatDataClaw 一致；选表/选指标块暂不支持）
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set 块类型：text / resource_link / image / resource（与对话 ChatDataClaw 一致；选表/选指标块暂不支持）
     * @param Type 块类型：text / resource_link / image / resource（与对话 ChatDataClaw 一致；选表/选指标块暂不支持）
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get 文本内容（type=text 时必填非空） 
     * @return Text 文本内容（type=text 时必填非空）
     */
    public String getText() {
        return this.Text;
    }

    /**
     * Set 文本内容（type=text 时必填非空）
     * @param Text 文本内容（type=text 时必填非空）
     */
    public void setText(String Text) {
        this.Text = Text;
    }

    /**
     * Get 资源 URI（resource_link 块必填；为临时签名 URL，后端按 Name 与 Files 匹配转存稳定引用、执行时现签；纯外链原样存储，失效风险由调用方自担） 
     * @return Uri 资源 URI（resource_link 块必填；为临时签名 URL，后端按 Name 与 Files 匹配转存稳定引用、执行时现签；纯外链原样存储，失效风险由调用方自担）
     */
    public String getUri() {
        return this.Uri;
    }

    /**
     * Set 资源 URI（resource_link 块必填；为临时签名 URL，后端按 Name 与 Files 匹配转存稳定引用、执行时现签；纯外链原样存储，失效风险由调用方自担）
     * @param Uri 资源 URI（resource_link 块必填；为临时签名 URL，后端按 Name 与 Files 匹配转存稳定引用、执行时现签；纯外链原样存储，失效风险由调用方自担）
     */
    public void setUri(String Uri) {
        this.Uri = Uri;
    }

    /**
     * Get 资源名（原始文件名；resource_link/image 块与 Files.Name 匹配的关键键） 
     * @return Name 资源名（原始文件名；resource_link/image 块与 Files.Name 匹配的关键键）
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 资源名（原始文件名；resource_link/image 块与 Files.Name 匹配的关键键）
     * @param Name 资源名（原始文件名；resource_link/image 块与 Files.Name 匹配的关键键）
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 展示标题（可空） 
     * @return Title 展示标题（可空）
     */
    public String getTitle() {
        return this.Title;
    }

    /**
     * Set 展示标题（可空）
     * @param Title 展示标题（可空）
     */
    public void setTitle(String Title) {
        this.Title = Title;
    }

    /**
     * Get MIME 类型 
     * @return MimeType MIME 类型
     */
    public String getMimeType() {
        return this.MimeType;
    }

    /**
     * Set MIME 类型
     * @param MimeType MIME 类型
     */
    public void setMimeType(String MimeType) {
        this.MimeType = MimeType;
    }

    /**
     * Get 前端 _meta 扁平结构的 JSON 字符串透传（含 base64 内嵌图片等；后端不解析、原样存储与回放） 
     * @return MetaJson 前端 _meta 扁平结构的 JSON 字符串透传（含 base64 内嵌图片等；后端不解析、原样存储与回放）
     */
    public String getMetaJson() {
        return this.MetaJson;
    }

    /**
     * Set 前端 _meta 扁平结构的 JSON 字符串透传（含 base64 内嵌图片等；后端不解析、原样存储与回放）
     * @param MetaJson 前端 _meta 扁平结构的 JSON 字符串透传（含 base64 内嵌图片等；后端不解析、原样存储与回放）
     */
    public void setMetaJson(String MetaJson) {
        this.MetaJson = MetaJson;
    }

    /**
     * Get <p>选表块服务端字段：Catalog 来源（仅 uri=databuddy://table/... 有意义；仅供后端绑定分析空间，不透传 ACP）</p> 
     * @return CatalogSource <p>选表块服务端字段：Catalog 来源（仅 uri=databuddy://table/... 有意义；仅供后端绑定分析空间，不透传 ACP）</p>
     */
    public String getCatalogSource() {
        return this.CatalogSource;
    }

    /**
     * Set <p>选表块服务端字段：Catalog 来源（仅 uri=databuddy://table/... 有意义；仅供后端绑定分析空间，不透传 ACP）</p>
     * @param CatalogSource <p>选表块服务端字段：Catalog 来源（仅 uri=databuddy://table/... 有意义；仅供后端绑定分析空间，不透传 ACP）</p>
     */
    public void setCatalogSource(String CatalogSource) {
        this.CatalogSource = CatalogSource;
    }

    /**
     * Get <p>选表块服务端字段：直连数据源连接 ID（与 CatalogSource 配套；仅供后端绑定分析空间，不透传 ACP）</p> 
     * @return ConnectionId <p>选表块服务端字段：直连数据源连接 ID（与 CatalogSource 配套；仅供后端绑定分析空间，不透传 ACP）</p>
     */
    public String getConnectionId() {
        return this.ConnectionId;
    }

    /**
     * Set <p>选表块服务端字段：直连数据源连接 ID（与 CatalogSource 配套；仅供后端绑定分析空间，不透传 ACP）</p>
     * @param ConnectionId <p>选表块服务端字段：直连数据源连接 ID（与 CatalogSource 配套；仅供后端绑定分析空间，不透传 ACP）</p>
     */
    public void setConnectionId(String ConnectionId) {
        this.ConnectionId = ConnectionId;
    }

    /**
     * Get <p>选指标块服务端字段：指标模型 ID（非表 uri 的 resource_link 块；仅供后端写入分析空间，不透传 ACP）</p> 
     * @return ResourceId <p>选指标块服务端字段：指标模型 ID（非表 uri 的 resource_link 块；仅供后端写入分析空间，不透传 ACP）</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>选指标块服务端字段：指标模型 ID（非表 uri 的 resource_link 块；仅供后端写入分析空间，不透传 ACP）</p>
     * @param ResourceId <p>选指标块服务端字段：指标模型 ID（非表 uri 的 resource_link 块；仅供后端写入分析空间，不透传 ACP）</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    public ScheduledTaskPromptBlock() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ScheduledTaskPromptBlock(ScheduledTaskPromptBlock source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Text != null) {
            this.Text = new String(source.Text);
        }
        if (source.Uri != null) {
            this.Uri = new String(source.Uri);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Title != null) {
            this.Title = new String(source.Title);
        }
        if (source.MimeType != null) {
            this.MimeType = new String(source.MimeType);
        }
        if (source.MetaJson != null) {
            this.MetaJson = new String(source.MetaJson);
        }
        if (source.CatalogSource != null) {
            this.CatalogSource = new String(source.CatalogSource);
        }
        if (source.ConnectionId != null) {
            this.ConnectionId = new String(source.ConnectionId);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Text", this.Text);
        this.setParamSimple(map, prefix + "Uri", this.Uri);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Title", this.Title);
        this.setParamSimple(map, prefix + "MimeType", this.MimeType);
        this.setParamSimple(map, prefix + "MetaJson", this.MetaJson);
        this.setParamSimple(map, prefix + "CatalogSource", this.CatalogSource);
        this.setParamSimple(map, prefix + "ConnectionId", this.ConnectionId);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);

    }
}

