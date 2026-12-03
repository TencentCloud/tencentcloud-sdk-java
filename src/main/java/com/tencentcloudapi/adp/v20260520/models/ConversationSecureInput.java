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
package com.tencentcloudapi.adp.v20260520.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ConversationSecureInput extends AbstractModel {

    /**
    * <p>安全输入组件标题</p>
    */
    @SerializedName("Title")
    @Expose
    private String Title;

    /**
    * <p>安全输入项</p>
    */
    @SerializedName("ItemList")
    @Expose
    private ConversationSecureInputItem [] ItemList;

    /**
     * Get <p>安全输入组件标题</p> 
     * @return Title <p>安全输入组件标题</p>
     */
    public String getTitle() {
        return this.Title;
    }

    /**
     * Set <p>安全输入组件标题</p>
     * @param Title <p>安全输入组件标题</p>
     */
    public void setTitle(String Title) {
        this.Title = Title;
    }

    /**
     * Get <p>安全输入项</p> 
     * @return ItemList <p>安全输入项</p>
     */
    public ConversationSecureInputItem [] getItemList() {
        return this.ItemList;
    }

    /**
     * Set <p>安全输入项</p>
     * @param ItemList <p>安全输入项</p>
     */
    public void setItemList(ConversationSecureInputItem [] ItemList) {
        this.ItemList = ItemList;
    }

    public ConversationSecureInput() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ConversationSecureInput(ConversationSecureInput source) {
        if (source.Title != null) {
            this.Title = new String(source.Title);
        }
        if (source.ItemList != null) {
            this.ItemList = new ConversationSecureInputItem[source.ItemList.length];
            for (int i = 0; i < source.ItemList.length; i++) {
                this.ItemList[i] = new ConversationSecureInputItem(source.ItemList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Title", this.Title);
        this.setParamArrayObj(map, prefix + "ItemList.", this.ItemList);

    }
}

