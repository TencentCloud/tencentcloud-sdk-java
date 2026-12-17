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

public class CustomPageItem extends AbstractModel {

    /**
    * <p>自定义页面ID</p>
    */
    @SerializedName("ID")
    @Expose
    private String ID;

    /**
    * <p>页面名</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>拦截或响应</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>系统默认或自定义</p>
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
    * <p>响应码</p>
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
    * <p>0待审核，1审核通过，2审核拒绝</p>
    */
    @SerializedName("Mode")
    @Expose
    private Long Mode;

    /**
    * <p>页面描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>页面的引用次数</p>
    */
    @SerializedName("PageRuleCount")
    @Expose
    private Long PageRuleCount;

    /**
    * <p>插入时间</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>标签信息</p>
    */
    @SerializedName("TagInfos")
    @Expose
    private TagInfo [] TagInfos;

    /**
     * Get <p>自定义页面ID</p> 
     * @return ID <p>自定义页面ID</p>
     */
    public String getID() {
        return this.ID;
    }

    /**
     * Set <p>自定义页面ID</p>
     * @param ID <p>自定义页面ID</p>
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Get <p>页面名</p> 
     * @return Name <p>页面名</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>页面名</p>
     * @param Name <p>页面名</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>拦截或响应</p> 
     * @return Type <p>拦截或响应</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>拦截或响应</p>
     * @param Type <p>拦截或响应</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>系统默认或自定义</p> 
     * @return Source <p>系统默认或自定义</p>
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set <p>系统默认或自定义</p>
     * @param Source <p>系统默认或自定义</p>
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    /**
     * Get <p>响应码</p> 
     * @return Status <p>响应码</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>响应码</p>
     * @param Status <p>响应码</p>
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
     * Get <p>0待审核，1审核通过，2审核拒绝</p> 
     * @return Mode <p>0待审核，1审核通过，2审核拒绝</p>
     */
    public Long getMode() {
        return this.Mode;
    }

    /**
     * Set <p>0待审核，1审核通过，2审核拒绝</p>
     * @param Mode <p>0待审核，1审核通过，2审核拒绝</p>
     */
    public void setMode(Long Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>页面描述</p> 
     * @return Description <p>页面描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>页面描述</p>
     * @param Description <p>页面描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>页面的引用次数</p> 
     * @return PageRuleCount <p>页面的引用次数</p>
     */
    public Long getPageRuleCount() {
        return this.PageRuleCount;
    }

    /**
     * Set <p>页面的引用次数</p>
     * @param PageRuleCount <p>页面的引用次数</p>
     */
    public void setPageRuleCount(Long PageRuleCount) {
        this.PageRuleCount = PageRuleCount;
    }

    /**
     * Get <p>插入时间</p> 
     * @return CreateTime <p>插入时间</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>插入时间</p>
     * @param CreateTime <p>插入时间</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>标签信息</p> 
     * @return TagInfos <p>标签信息</p>
     */
    public TagInfo [] getTagInfos() {
        return this.TagInfos;
    }

    /**
     * Set <p>标签信息</p>
     * @param TagInfos <p>标签信息</p>
     */
    public void setTagInfos(TagInfo [] TagInfos) {
        this.TagInfos = TagInfos;
    }

    public CustomPageItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomPageItem(CustomPageItem source) {
        if (source.ID != null) {
            this.ID = new String(source.ID);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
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
        if (source.Mode != null) {
            this.Mode = new Long(source.Mode);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.PageRuleCount != null) {
            this.PageRuleCount = new Long(source.PageRuleCount);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.TagInfos != null) {
            this.TagInfos = new TagInfo[source.TagInfos.length];
            for (int i = 0; i < source.TagInfos.length; i++) {
                this.TagInfos[i] = new TagInfo(source.TagInfos[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ID", this.ID);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Source", this.Source);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "ContentType", this.ContentType);
        this.setParamSimple(map, prefix + "Html", this.Html);
        this.setParamArrayObj(map, prefix + "CustomHeaders.", this.CustomHeaders);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "PageRuleCount", this.PageRuleCount);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamArrayObj(map, prefix + "TagInfos.", this.TagInfos);

    }
}

