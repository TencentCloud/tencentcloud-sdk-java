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
package com.tencentcloudapi.dts.v20211206.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CompareObject extends AbstractModel {

    /**
    * <p>对象模式 整实例-all,部分对象-partial</p>
    */
    @SerializedName("ObjectMode")
    @Expose
    private String ObjectMode;

    /**
    * <p>对象列表</p>
    */
    @SerializedName("ObjectItems")
    @Expose
    private CompareObjectItem [] ObjectItems;

    /**
    * <p>高级对象类型，目前只支持mongodb链路。如index(索引),shardkey(片键),schema(库表)</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AdvancedObjects")
    @Expose
    private String [] AdvancedObjects;

    /**
    * <p>透传额外参数，支持redis链路在一致性校验时可设置迁移过滤规则的子集。透传示例：<br>{<br>    &quot;Key&quot;: &quot;ComparePrefixCollect&quot;,    //需要校验的key前缀，集合元素必须小于等于配置迁移任务中PrefixCollect元素，若不传默认为PrefixCollect<br>    &quot;Value&quot;: &quot;["prefix-1","prefix-2"]&quot;    //key前缀值，值为array字符串<br>},<br>{<br>    &quot;Key&quot;: &quot;ComparePrefixFilter&quot;,    //校验时需要过滤的key前缀，集合元素必须大于等于配置迁移任务中PrefixFilter元素，若不传默认为PrefixFilter<br>    &quot;Value&quot;: &quot;["prefix-1","prefix-2","prefix-3","prefix-4"]&quot;    //key前缀值，值为array字符串<br>}</p>
    */
    @SerializedName("ExtraAttr")
    @Expose
    private CompareKeyValuePairOpt [] ExtraAttr;

    /**
     * Get <p>对象模式 整实例-all,部分对象-partial</p> 
     * @return ObjectMode <p>对象模式 整实例-all,部分对象-partial</p>
     */
    public String getObjectMode() {
        return this.ObjectMode;
    }

    /**
     * Set <p>对象模式 整实例-all,部分对象-partial</p>
     * @param ObjectMode <p>对象模式 整实例-all,部分对象-partial</p>
     */
    public void setObjectMode(String ObjectMode) {
        this.ObjectMode = ObjectMode;
    }

    /**
     * Get <p>对象列表</p> 
     * @return ObjectItems <p>对象列表</p>
     */
    public CompareObjectItem [] getObjectItems() {
        return this.ObjectItems;
    }

    /**
     * Set <p>对象列表</p>
     * @param ObjectItems <p>对象列表</p>
     */
    public void setObjectItems(CompareObjectItem [] ObjectItems) {
        this.ObjectItems = ObjectItems;
    }

    /**
     * Get <p>高级对象类型，目前只支持mongodb链路。如index(索引),shardkey(片键),schema(库表)</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AdvancedObjects <p>高级对象类型，目前只支持mongodb链路。如index(索引),shardkey(片键),schema(库表)</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getAdvancedObjects() {
        return this.AdvancedObjects;
    }

    /**
     * Set <p>高级对象类型，目前只支持mongodb链路。如index(索引),shardkey(片键),schema(库表)</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AdvancedObjects <p>高级对象类型，目前只支持mongodb链路。如index(索引),shardkey(片键),schema(库表)</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAdvancedObjects(String [] AdvancedObjects) {
        this.AdvancedObjects = AdvancedObjects;
    }

    /**
     * Get <p>透传额外参数，支持redis链路在一致性校验时可设置迁移过滤规则的子集。透传示例：<br>{<br>    &quot;Key&quot;: &quot;ComparePrefixCollect&quot;,    //需要校验的key前缀，集合元素必须小于等于配置迁移任务中PrefixCollect元素，若不传默认为PrefixCollect<br>    &quot;Value&quot;: &quot;["prefix-1","prefix-2"]&quot;    //key前缀值，值为array字符串<br>},<br>{<br>    &quot;Key&quot;: &quot;ComparePrefixFilter&quot;,    //校验时需要过滤的key前缀，集合元素必须大于等于配置迁移任务中PrefixFilter元素，若不传默认为PrefixFilter<br>    &quot;Value&quot;: &quot;["prefix-1","prefix-2","prefix-3","prefix-4"]&quot;    //key前缀值，值为array字符串<br>}</p> 
     * @return ExtraAttr <p>透传额外参数，支持redis链路在一致性校验时可设置迁移过滤规则的子集。透传示例：<br>{<br>    &quot;Key&quot;: &quot;ComparePrefixCollect&quot;,    //需要校验的key前缀，集合元素必须小于等于配置迁移任务中PrefixCollect元素，若不传默认为PrefixCollect<br>    &quot;Value&quot;: &quot;["prefix-1","prefix-2"]&quot;    //key前缀值，值为array字符串<br>},<br>{<br>    &quot;Key&quot;: &quot;ComparePrefixFilter&quot;,    //校验时需要过滤的key前缀，集合元素必须大于等于配置迁移任务中PrefixFilter元素，若不传默认为PrefixFilter<br>    &quot;Value&quot;: &quot;["prefix-1","prefix-2","prefix-3","prefix-4"]&quot;    //key前缀值，值为array字符串<br>}</p>
     */
    public CompareKeyValuePairOpt [] getExtraAttr() {
        return this.ExtraAttr;
    }

    /**
     * Set <p>透传额外参数，支持redis链路在一致性校验时可设置迁移过滤规则的子集。透传示例：<br>{<br>    &quot;Key&quot;: &quot;ComparePrefixCollect&quot;,    //需要校验的key前缀，集合元素必须小于等于配置迁移任务中PrefixCollect元素，若不传默认为PrefixCollect<br>    &quot;Value&quot;: &quot;["prefix-1","prefix-2"]&quot;    //key前缀值，值为array字符串<br>},<br>{<br>    &quot;Key&quot;: &quot;ComparePrefixFilter&quot;,    //校验时需要过滤的key前缀，集合元素必须大于等于配置迁移任务中PrefixFilter元素，若不传默认为PrefixFilter<br>    &quot;Value&quot;: &quot;["prefix-1","prefix-2","prefix-3","prefix-4"]&quot;    //key前缀值，值为array字符串<br>}</p>
     * @param ExtraAttr <p>透传额外参数，支持redis链路在一致性校验时可设置迁移过滤规则的子集。透传示例：<br>{<br>    &quot;Key&quot;: &quot;ComparePrefixCollect&quot;,    //需要校验的key前缀，集合元素必须小于等于配置迁移任务中PrefixCollect元素，若不传默认为PrefixCollect<br>    &quot;Value&quot;: &quot;["prefix-1","prefix-2"]&quot;    //key前缀值，值为array字符串<br>},<br>{<br>    &quot;Key&quot;: &quot;ComparePrefixFilter&quot;,    //校验时需要过滤的key前缀，集合元素必须大于等于配置迁移任务中PrefixFilter元素，若不传默认为PrefixFilter<br>    &quot;Value&quot;: &quot;["prefix-1","prefix-2","prefix-3","prefix-4"]&quot;    //key前缀值，值为array字符串<br>}</p>
     */
    public void setExtraAttr(CompareKeyValuePairOpt [] ExtraAttr) {
        this.ExtraAttr = ExtraAttr;
    }

    public CompareObject() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CompareObject(CompareObject source) {
        if (source.ObjectMode != null) {
            this.ObjectMode = new String(source.ObjectMode);
        }
        if (source.ObjectItems != null) {
            this.ObjectItems = new CompareObjectItem[source.ObjectItems.length];
            for (int i = 0; i < source.ObjectItems.length; i++) {
                this.ObjectItems[i] = new CompareObjectItem(source.ObjectItems[i]);
            }
        }
        if (source.AdvancedObjects != null) {
            this.AdvancedObjects = new String[source.AdvancedObjects.length];
            for (int i = 0; i < source.AdvancedObjects.length; i++) {
                this.AdvancedObjects[i] = new String(source.AdvancedObjects[i]);
            }
        }
        if (source.ExtraAttr != null) {
            this.ExtraAttr = new CompareKeyValuePairOpt[source.ExtraAttr.length];
            for (int i = 0; i < source.ExtraAttr.length; i++) {
                this.ExtraAttr[i] = new CompareKeyValuePairOpt(source.ExtraAttr[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ObjectMode", this.ObjectMode);
        this.setParamArrayObj(map, prefix + "ObjectItems.", this.ObjectItems);
        this.setParamArraySimple(map, prefix + "AdvancedObjects.", this.AdvancedObjects);
        this.setParamArrayObj(map, prefix + "ExtraAttr.", this.ExtraAttr);

    }
}

