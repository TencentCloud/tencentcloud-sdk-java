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
package com.tencentcloudapi.scf.v20180416.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class PublishLayerVersionRequest extends AbstractModel {

    /**
    * <p>层名称，支持26个英文字母大小写、数字、连接符和下划线，第一个字符只能以字母开头，最后一个字符不能为连接符或者下划线，名称长度为 2–60 个字符</p>
    */
    @SerializedName("LayerName")
    @Expose
    private String LayerName;

    /**
    * <p>层适用的运行时，可多选，可选的值对应函数的 Runtime 可选值。</p>
    */
    @SerializedName("CompatibleRuntimes")
    @Expose
    private String [] CompatibleRuntimes;

    /**
    * <p>层的文件来源或文件内容</p>
    */
    @SerializedName("Content")
    @Expose
    private Code Content;

    /**
    * <p>层的版本的描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>层的软件许可证</p>
    */
    @SerializedName("LicenseInfo")
    @Expose
    private String LicenseInfo;

    /**
    * <p>层Tag 参数，以键值对数组形式传入</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
     * Get <p>层名称，支持26个英文字母大小写、数字、连接符和下划线，第一个字符只能以字母开头，最后一个字符不能为连接符或者下划线，名称长度为 2–60 个字符</p> 
     * @return LayerName <p>层名称，支持26个英文字母大小写、数字、连接符和下划线，第一个字符只能以字母开头，最后一个字符不能为连接符或者下划线，名称长度为 2–60 个字符</p>
     */
    public String getLayerName() {
        return this.LayerName;
    }

    /**
     * Set <p>层名称，支持26个英文字母大小写、数字、连接符和下划线，第一个字符只能以字母开头，最后一个字符不能为连接符或者下划线，名称长度为 2–60 个字符</p>
     * @param LayerName <p>层名称，支持26个英文字母大小写、数字、连接符和下划线，第一个字符只能以字母开头，最后一个字符不能为连接符或者下划线，名称长度为 2–60 个字符</p>
     */
    public void setLayerName(String LayerName) {
        this.LayerName = LayerName;
    }

    /**
     * Get <p>层适用的运行时，可多选，可选的值对应函数的 Runtime 可选值。</p> 
     * @return CompatibleRuntimes <p>层适用的运行时，可多选，可选的值对应函数的 Runtime 可选值。</p>
     */
    public String [] getCompatibleRuntimes() {
        return this.CompatibleRuntimes;
    }

    /**
     * Set <p>层适用的运行时，可多选，可选的值对应函数的 Runtime 可选值。</p>
     * @param CompatibleRuntimes <p>层适用的运行时，可多选，可选的值对应函数的 Runtime 可选值。</p>
     */
    public void setCompatibleRuntimes(String [] CompatibleRuntimes) {
        this.CompatibleRuntimes = CompatibleRuntimes;
    }

    /**
     * Get <p>层的文件来源或文件内容</p> 
     * @return Content <p>层的文件来源或文件内容</p>
     */
    public Code getContent() {
        return this.Content;
    }

    /**
     * Set <p>层的文件来源或文件内容</p>
     * @param Content <p>层的文件来源或文件内容</p>
     */
    public void setContent(Code Content) {
        this.Content = Content;
    }

    /**
     * Get <p>层的版本的描述</p> 
     * @return Description <p>层的版本的描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>层的版本的描述</p>
     * @param Description <p>层的版本的描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>层的软件许可证</p> 
     * @return LicenseInfo <p>层的软件许可证</p>
     */
    public String getLicenseInfo() {
        return this.LicenseInfo;
    }

    /**
     * Set <p>层的软件许可证</p>
     * @param LicenseInfo <p>层的软件许可证</p>
     */
    public void setLicenseInfo(String LicenseInfo) {
        this.LicenseInfo = LicenseInfo;
    }

    /**
     * Get <p>层Tag 参数，以键值对数组形式传入</p> 
     * @return Tags <p>层Tag 参数，以键值对数组形式传入</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>层Tag 参数，以键值对数组形式传入</p>
     * @param Tags <p>层Tag 参数，以键值对数组形式传入</p>
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    public PublishLayerVersionRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PublishLayerVersionRequest(PublishLayerVersionRequest source) {
        if (source.LayerName != null) {
            this.LayerName = new String(source.LayerName);
        }
        if (source.CompatibleRuntimes != null) {
            this.CompatibleRuntimes = new String[source.CompatibleRuntimes.length];
            for (int i = 0; i < source.CompatibleRuntimes.length; i++) {
                this.CompatibleRuntimes[i] = new String(source.CompatibleRuntimes[i]);
            }
        }
        if (source.Content != null) {
            this.Content = new Code(source.Content);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.LicenseInfo != null) {
            this.LicenseInfo = new String(source.LicenseInfo);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LayerName", this.LayerName);
        this.setParamArraySimple(map, prefix + "CompatibleRuntimes.", this.CompatibleRuntimes);
        this.setParamObj(map, prefix + "Content.", this.Content);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "LicenseInfo", this.LicenseInfo);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

