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

public class TagValueItem extends AbstractModel {

    /**
    * 标签值主键ID
    */
    @SerializedName("TagValueId")
    @Expose
    private String TagValueId;

    /**
    * 所属标签ID
    */
    @SerializedName("TagId")
    @Expose
    private String TagId;

    /**
    * 标签值内容
    */
    @SerializedName("TagValue")
    @Expose
    private String TagValue;

    /**
    * 标签值权重，正整数；值越小排序越靠前，默认为1
    */
    @SerializedName("Weight")
    @Expose
    private Long Weight;

    /**
    * 创建人腾讯云子账号UIN
    */
    @SerializedName("CreateUserUin")
    @Expose
    private String CreateUserUin;

    /**
    * 最后修改人腾讯云子账号UIN
    */
    @SerializedName("UpdateUserUin")
    @Expose
    private String UpdateUserUin;

    /**
    * 创建时间（毫秒时间戳）
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * 更新时间（毫秒时间戳）
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
     * Get 标签值主键ID 
     * @return TagValueId 标签值主键ID
     */
    public String getTagValueId() {
        return this.TagValueId;
    }

    /**
     * Set 标签值主键ID
     * @param TagValueId 标签值主键ID
     */
    public void setTagValueId(String TagValueId) {
        this.TagValueId = TagValueId;
    }

    /**
     * Get 所属标签ID 
     * @return TagId 所属标签ID
     */
    public String getTagId() {
        return this.TagId;
    }

    /**
     * Set 所属标签ID
     * @param TagId 所属标签ID
     */
    public void setTagId(String TagId) {
        this.TagId = TagId;
    }

    /**
     * Get 标签值内容 
     * @return TagValue 标签值内容
     */
    public String getTagValue() {
        return this.TagValue;
    }

    /**
     * Set 标签值内容
     * @param TagValue 标签值内容
     */
    public void setTagValue(String TagValue) {
        this.TagValue = TagValue;
    }

    /**
     * Get 标签值权重，正整数；值越小排序越靠前，默认为1 
     * @return Weight 标签值权重，正整数；值越小排序越靠前，默认为1
     */
    public Long getWeight() {
        return this.Weight;
    }

    /**
     * Set 标签值权重，正整数；值越小排序越靠前，默认为1
     * @param Weight 标签值权重，正整数；值越小排序越靠前，默认为1
     */
    public void setWeight(Long Weight) {
        this.Weight = Weight;
    }

    /**
     * Get 创建人腾讯云子账号UIN 
     * @return CreateUserUin 创建人腾讯云子账号UIN
     */
    public String getCreateUserUin() {
        return this.CreateUserUin;
    }

    /**
     * Set 创建人腾讯云子账号UIN
     * @param CreateUserUin 创建人腾讯云子账号UIN
     */
    public void setCreateUserUin(String CreateUserUin) {
        this.CreateUserUin = CreateUserUin;
    }

    /**
     * Get 最后修改人腾讯云子账号UIN 
     * @return UpdateUserUin 最后修改人腾讯云子账号UIN
     */
    public String getUpdateUserUin() {
        return this.UpdateUserUin;
    }

    /**
     * Set 最后修改人腾讯云子账号UIN
     * @param UpdateUserUin 最后修改人腾讯云子账号UIN
     */
    public void setUpdateUserUin(String UpdateUserUin) {
        this.UpdateUserUin = UpdateUserUin;
    }

    /**
     * Get 创建时间（毫秒时间戳） 
     * @return CreateTime 创建时间（毫秒时间戳）
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set 创建时间（毫秒时间戳）
     * @param CreateTime 创建时间（毫秒时间戳）
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get 更新时间（毫秒时间戳） 
     * @return ModifyTime 更新时间（毫秒时间戳）
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set 更新时间（毫秒时间戳）
     * @param ModifyTime 更新时间（毫秒时间戳）
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    public TagValueItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TagValueItem(TagValueItem source) {
        if (source.TagValueId != null) {
            this.TagValueId = new String(source.TagValueId);
        }
        if (source.TagId != null) {
            this.TagId = new String(source.TagId);
        }
        if (source.TagValue != null) {
            this.TagValue = new String(source.TagValue);
        }
        if (source.Weight != null) {
            this.Weight = new Long(source.Weight);
        }
        if (source.CreateUserUin != null) {
            this.CreateUserUin = new String(source.CreateUserUin);
        }
        if (source.UpdateUserUin != null) {
            this.UpdateUserUin = new String(source.UpdateUserUin);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagValueId", this.TagValueId);
        this.setParamSimple(map, prefix + "TagId", this.TagId);
        this.setParamSimple(map, prefix + "TagValue", this.TagValue);
        this.setParamSimple(map, prefix + "Weight", this.Weight);
        this.setParamSimple(map, prefix + "CreateUserUin", this.CreateUserUin);
        this.setParamSimple(map, prefix + "UpdateUserUin", this.UpdateUserUin);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);

    }
}

