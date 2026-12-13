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

public class SubAppIdInfo extends AbstractModel {

    /**
    * <p>子应用 ID。</p>
    */
    @SerializedName("SubAppId")
    @Expose
    private Long SubAppId;

    /**
    * <p>子应用名称。</p>
    */
    @SerializedName("SubAppIdName")
    @Expose
    private String SubAppIdName;

    /**
    * <p>子应用简介。</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>子应用创建时间，采用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>子应用状态，有效值：</p><li>On：启用；</li><li>Off：停用。</li><li>Destroying：销毁中。</li><li>Destroyed：销毁完成。</li>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>子应用名称（该字段已不推荐使用，建议使用新的子应用名称字段 SubAppIdName）。</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>此应用的模式，可选值为：</p><ul><li>fileid：仅FileID模式</li><li><ul><li>fileid+path：FileID &amp; Path模式<br>留空时默认选择仅FileID模式</li></ul></li></ul>
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * <p>子应用已启用的存储地域。</p>
    */
    @SerializedName("StorageRegions")
    @Expose
    private String [] StorageRegions;

    /**
    * <p>子应用绑定的tag。</p>
    */
    @SerializedName("Tags")
    @Expose
    private ResourceTag [] Tags;

    /**
     * Get <p>子应用 ID。</p> 
     * @return SubAppId <p>子应用 ID。</p>
     */
    public Long getSubAppId() {
        return this.SubAppId;
    }

    /**
     * Set <p>子应用 ID。</p>
     * @param SubAppId <p>子应用 ID。</p>
     */
    public void setSubAppId(Long SubAppId) {
        this.SubAppId = SubAppId;
    }

    /**
     * Get <p>子应用名称。</p> 
     * @return SubAppIdName <p>子应用名称。</p>
     */
    public String getSubAppIdName() {
        return this.SubAppIdName;
    }

    /**
     * Set <p>子应用名称。</p>
     * @param SubAppIdName <p>子应用名称。</p>
     */
    public void setSubAppIdName(String SubAppIdName) {
        this.SubAppIdName = SubAppIdName;
    }

    /**
     * Get <p>子应用简介。</p> 
     * @return Description <p>子应用简介。</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>子应用简介。</p>
     * @param Description <p>子应用简介。</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>子应用创建时间，采用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p> 
     * @return CreateTime <p>子应用创建时间，采用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>子应用创建时间，采用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
     * @param CreateTime <p>子应用创建时间，采用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>子应用状态，有效值：</p><li>On：启用；</li><li>Off：停用。</li><li>Destroying：销毁中。</li><li>Destroyed：销毁完成。</li> 
     * @return Status <p>子应用状态，有效值：</p><li>On：启用；</li><li>Off：停用。</li><li>Destroying：销毁中。</li><li>Destroyed：销毁完成。</li>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>子应用状态，有效值：</p><li>On：启用；</li><li>Off：停用。</li><li>Destroying：销毁中。</li><li>Destroyed：销毁完成。</li>
     * @param Status <p>子应用状态，有效值：</p><li>On：启用；</li><li>Off：停用。</li><li>Destroying：销毁中。</li><li>Destroyed：销毁完成。</li>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>子应用名称（该字段已不推荐使用，建议使用新的子应用名称字段 SubAppIdName）。</p> 
     * @return Name <p>子应用名称（该字段已不推荐使用，建议使用新的子应用名称字段 SubAppIdName）。</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>子应用名称（该字段已不推荐使用，建议使用新的子应用名称字段 SubAppIdName）。</p>
     * @param Name <p>子应用名称（该字段已不推荐使用，建议使用新的子应用名称字段 SubAppIdName）。</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>此应用的模式，可选值为：</p><ul><li>fileid：仅FileID模式</li><li><ul><li>fileid+path：FileID &amp; Path模式<br>留空时默认选择仅FileID模式</li></ul></li></ul> 
     * @return Mode <p>此应用的模式，可选值为：</p><ul><li>fileid：仅FileID模式</li><li><ul><li>fileid+path：FileID &amp; Path模式<br>留空时默认选择仅FileID模式</li></ul></li></ul>
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set <p>此应用的模式，可选值为：</p><ul><li>fileid：仅FileID模式</li><li><ul><li>fileid+path：FileID &amp; Path模式<br>留空时默认选择仅FileID模式</li></ul></li></ul>
     * @param Mode <p>此应用的模式，可选值为：</p><ul><li>fileid：仅FileID模式</li><li><ul><li>fileid+path：FileID &amp; Path模式<br>留空时默认选择仅FileID模式</li></ul></li></ul>
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>子应用已启用的存储地域。</p> 
     * @return StorageRegions <p>子应用已启用的存储地域。</p>
     */
    public String [] getStorageRegions() {
        return this.StorageRegions;
    }

    /**
     * Set <p>子应用已启用的存储地域。</p>
     * @param StorageRegions <p>子应用已启用的存储地域。</p>
     */
    public void setStorageRegions(String [] StorageRegions) {
        this.StorageRegions = StorageRegions;
    }

    /**
     * Get <p>子应用绑定的tag。</p> 
     * @return Tags <p>子应用绑定的tag。</p>
     */
    public ResourceTag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>子应用绑定的tag。</p>
     * @param Tags <p>子应用绑定的tag。</p>
     */
    public void setTags(ResourceTag [] Tags) {
        this.Tags = Tags;
    }

    public SubAppIdInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SubAppIdInfo(SubAppIdInfo source) {
        if (source.SubAppId != null) {
            this.SubAppId = new Long(source.SubAppId);
        }
        if (source.SubAppIdName != null) {
            this.SubAppIdName = new String(source.SubAppIdName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.StorageRegions != null) {
            this.StorageRegions = new String[source.StorageRegions.length];
            for (int i = 0; i < source.StorageRegions.length; i++) {
                this.StorageRegions[i] = new String(source.StorageRegions[i]);
            }
        }
        if (source.Tags != null) {
            this.Tags = new ResourceTag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new ResourceTag(source.Tags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SubAppId", this.SubAppId);
        this.setParamSimple(map, prefix + "SubAppIdName", this.SubAppIdName);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamArraySimple(map, prefix + "StorageRegions.", this.StorageRegions);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

