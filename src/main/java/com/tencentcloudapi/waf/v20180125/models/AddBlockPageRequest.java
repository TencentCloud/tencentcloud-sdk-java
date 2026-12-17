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
package com.tencentcloudapi.waf.v20180125.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AddBlockPageRequest extends AbstractModel {

    /**
    * <p>展示的名称，长度不能超过30个字符</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>HTTP状态码，可选的为2XX、4XX、624（CLB-WAF类型的域名只允许应用状态码为624的自定义拦截页面）</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>HTTP返回的Content-Type，可选的为application/json、application/html、text/html</p>
    */
    @SerializedName("ContentType")
    @Expose
    private String ContentType;

    /**
    * <p>自定义页面的HTML代码，长度不能超过10240个字符</p>
    */
    @SerializedName("Html")
    @Expose
    private String Html;

    /**
    * <p>自定义头部信息</p>
    */
    @SerializedName("CustomHeaders")
    @Expose
    private CustomHeader [] CustomHeaders;

    /**
    * <p>记录ID，新增传空；编辑则传对应ID接口</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>页面描述</p>
    */
    @SerializedName("Desc")
    @Expose
    private String Desc;

    /**
    * <p>标签信息</p>
    */
    @SerializedName("Tags")
    @Expose
    private TagInfo [] Tags;

    /**
     * Get <p>展示的名称，长度不能超过30个字符</p> 
     * @return Name <p>展示的名称，长度不能超过30个字符</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>展示的名称，长度不能超过30个字符</p>
     * @param Name <p>展示的名称，长度不能超过30个字符</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>HTTP状态码，可选的为2XX、4XX、624（CLB-WAF类型的域名只允许应用状态码为624的自定义拦截页面）</p> 
     * @return Status <p>HTTP状态码，可选的为2XX、4XX、624（CLB-WAF类型的域名只允许应用状态码为624的自定义拦截页面）</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>HTTP状态码，可选的为2XX、4XX、624（CLB-WAF类型的域名只允许应用状态码为624的自定义拦截页面）</p>
     * @param Status <p>HTTP状态码，可选的为2XX、4XX、624（CLB-WAF类型的域名只允许应用状态码为624的自定义拦截页面）</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>HTTP返回的Content-Type，可选的为application/json、application/html、text/html</p> 
     * @return ContentType <p>HTTP返回的Content-Type，可选的为application/json、application/html、text/html</p>
     */
    public String getContentType() {
        return this.ContentType;
    }

    /**
     * Set <p>HTTP返回的Content-Type，可选的为application/json、application/html、text/html</p>
     * @param ContentType <p>HTTP返回的Content-Type，可选的为application/json、application/html、text/html</p>
     */
    public void setContentType(String ContentType) {
        this.ContentType = ContentType;
    }

    /**
     * Get <p>自定义页面的HTML代码，长度不能超过10240个字符</p> 
     * @return Html <p>自定义页面的HTML代码，长度不能超过10240个字符</p>
     */
    public String getHtml() {
        return this.Html;
    }

    /**
     * Set <p>自定义页面的HTML代码，长度不能超过10240个字符</p>
     * @param Html <p>自定义页面的HTML代码，长度不能超过10240个字符</p>
     */
    public void setHtml(String Html) {
        this.Html = Html;
    }

    /**
     * Get <p>自定义头部信息</p> 
     * @return CustomHeaders <p>自定义头部信息</p>
     */
    public CustomHeader [] getCustomHeaders() {
        return this.CustomHeaders;
    }

    /**
     * Set <p>自定义头部信息</p>
     * @param CustomHeaders <p>自定义头部信息</p>
     */
    public void setCustomHeaders(CustomHeader [] CustomHeaders) {
        this.CustomHeaders = CustomHeaders;
    }

    /**
     * Get <p>记录ID，新增传空；编辑则传对应ID接口</p> 
     * @return Id <p>记录ID，新增传空；编辑则传对应ID接口</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>记录ID，新增传空；编辑则传对应ID接口</p>
     * @param Id <p>记录ID，新增传空；编辑则传对应ID接口</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>页面描述</p> 
     * @return Desc <p>页面描述</p>
     */
    public String getDesc() {
        return this.Desc;
    }

    /**
     * Set <p>页面描述</p>
     * @param Desc <p>页面描述</p>
     */
    public void setDesc(String Desc) {
        this.Desc = Desc;
    }

    /**
     * Get <p>标签信息</p> 
     * @return Tags <p>标签信息</p>
     */
    public TagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>标签信息</p>
     * @param Tags <p>标签信息</p>
     */
    public void setTags(TagInfo [] Tags) {
        this.Tags = Tags;
    }

    public AddBlockPageRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AddBlockPageRequest(AddBlockPageRequest source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.ContentType != null) {
            this.ContentType = new String(source.ContentType);
        }
        if (source.Html != null) {
            this.Html = new String(source.Html);
        }
        if (source.CustomHeaders != null) {
            this.CustomHeaders = new CustomHeader[source.CustomHeaders.length];
            for (int i = 0; i < source.CustomHeaders.length; i++) {
                this.CustomHeaders[i] = new CustomHeader(source.CustomHeaders[i]);
            }
        }
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Desc != null) {
            this.Desc = new String(source.Desc);
        }
        if (source.Tags != null) {
            this.Tags = new TagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new TagInfo(source.Tags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "ContentType", this.ContentType);
        this.setParamSimple(map, prefix + "Html", this.Html);
        this.setParamArrayObj(map, prefix + "CustomHeaders.", this.CustomHeaders);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Desc", this.Desc);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

