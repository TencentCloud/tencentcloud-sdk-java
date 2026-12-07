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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyExposureTagRequest extends AbstractModel {

    /**
    * <p>云边界分析ID集合</p>
    */
    @SerializedName("ExposureIDs")
    @Expose
    private Long [] ExposureIDs;

    /**
    * <p>标签</p>
    */
    @SerializedName("Tag")
    @Expose
    private String Tag;

    /**
    * <p>集团账号的成员id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>备注</p>
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
     * Get <p>云边界分析ID集合</p> 
     * @return ExposureIDs <p>云边界分析ID集合</p>
     */
    public Long [] getExposureIDs() {
        return this.ExposureIDs;
    }

    /**
     * Set <p>云边界分析ID集合</p>
     * @param ExposureIDs <p>云边界分析ID集合</p>
     */
    public void setExposureIDs(Long [] ExposureIDs) {
        this.ExposureIDs = ExposureIDs;
    }

    /**
     * Get <p>标签</p> 
     * @return Tag <p>标签</p>
     */
    public String getTag() {
        return this.Tag;
    }

    /**
     * Set <p>标签</p>
     * @param Tag <p>标签</p>
     */
    public void setTag(String Tag) {
        this.Tag = Tag;
    }

    /**
     * Get <p>集团账号的成员id</p> 
     * @return MemberId <p>集团账号的成员id</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>集团账号的成员id</p>
     * @param MemberId <p>集团账号的成员id</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>备注</p> 
     * @return Comment <p>备注</p>
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set <p>备注</p>
     * @param Comment <p>备注</p>
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    public ModifyExposureTagRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyExposureTagRequest(ModifyExposureTagRequest source) {
        if (source.ExposureIDs != null) {
            this.ExposureIDs = new Long[source.ExposureIDs.length];
            for (int i = 0; i < source.ExposureIDs.length; i++) {
                this.ExposureIDs[i] = new Long(source.ExposureIDs[i]);
            }
        }
        if (source.Tag != null) {
            this.Tag = new String(source.Tag);
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "ExposureIDs.", this.ExposureIDs);
        this.setParamSimple(map, prefix + "Tag", this.Tag);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamSimple(map, prefix + "Comment", this.Comment);

    }
}

