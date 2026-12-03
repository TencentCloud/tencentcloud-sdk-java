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

public class CreateTagsRsp extends AbstractModel {

    /**
    * 响应消息
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
    * 创建成功的标签ID列表
    */
    @SerializedName("TagIds")
    @Expose
    private String [] TagIds;

    /**
    * 标签与标签值的关联关系列表
    */
    @SerializedName("Tags")
    @Expose
    private TagIdRelation [] Tags;

    /**
    * 每个标签的创建结果（顺序与请求 Tags[] 一一对应）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Items")
    @Expose
    private CreateTagResultItem [] Items;

    /**
     * Get 响应消息 
     * @return Message 响应消息
     */
    public String getMessage() {
        return this.Message;
    }

    /**
     * Set 响应消息
     * @param Message 响应消息
     */
    public void setMessage(String Message) {
        this.Message = Message;
    }

    /**
     * Get 创建成功的标签ID列表 
     * @return TagIds 创建成功的标签ID列表
     */
    public String [] getTagIds() {
        return this.TagIds;
    }

    /**
     * Set 创建成功的标签ID列表
     * @param TagIds 创建成功的标签ID列表
     */
    public void setTagIds(String [] TagIds) {
        this.TagIds = TagIds;
    }

    /**
     * Get 标签与标签值的关联关系列表 
     * @return Tags 标签与标签值的关联关系列表
     */
    public TagIdRelation [] getTags() {
        return this.Tags;
    }

    /**
     * Set 标签与标签值的关联关系列表
     * @param Tags 标签与标签值的关联关系列表
     */
    public void setTags(TagIdRelation [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get 每个标签的创建结果（顺序与请求 Tags[] 一一对应）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Items 每个标签的创建结果（顺序与请求 Tags[] 一一对应）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CreateTagResultItem [] getItems() {
        return this.Items;
    }

    /**
     * Set 每个标签的创建结果（顺序与请求 Tags[] 一一对应）
注意：此字段可能返回 null，表示取不到有效值。
     * @param Items 每个标签的创建结果（顺序与请求 Tags[] 一一对应）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setItems(CreateTagResultItem [] Items) {
        this.Items = Items;
    }

    public CreateTagsRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateTagsRsp(CreateTagsRsp source) {
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
        if (source.TagIds != null) {
            this.TagIds = new String[source.TagIds.length];
            for (int i = 0; i < source.TagIds.length; i++) {
                this.TagIds[i] = new String(source.TagIds[i]);
            }
        }
        if (source.Tags != null) {
            this.Tags = new TagIdRelation[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new TagIdRelation(source.Tags[i]);
            }
        }
        if (source.Items != null) {
            this.Items = new CreateTagResultItem[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new CreateTagResultItem(source.Items[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Message", this.Message);
        this.setParamArraySimple(map, prefix + "TagIds.", this.TagIds);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamArrayObj(map, prefix + "Items.", this.Items);

    }
}

