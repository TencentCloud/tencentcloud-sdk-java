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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWLLMParamRewriteAction extends AbstractModel {

    /**
    * <p>动作。取值：</p><ul><li>add：仅当目标不存在时写入</li><li>set：覆盖已有值，不存在则创建</li><li>remove：删除</li><li>rename：重命名<br>与旧接口相同。旧结构的 rename 仅响应 Body 支持，新路径写在 Value。有序规则的 rename 新路径写在 NewKey，不要传 Type 和 Value。</li></ul>
    */
    @SerializedName("Operate")
    @Expose
    private String Operate;

    /**
    * <p>参数路径。最大 128 字符。未转义的点号表示分层，反斜杠加点表示键名里的点。不支持数组下标。旧结构中，请求 Body 最多 1 个未转义点号，响应 Body 最多 2 个。有序规则的路径最多 5 段。查询参数不能分层，只允许字母、数字、下划线和中划线。</p>
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * <p>参数类型。取值：</p><ul><li>string：字符串</li><li>number：数字</li><li>boolean：布尔</li><li>json：对象或数组</li><li>unset：仅 Legacy 为 true 的兼容动作使用<br>add 和 set 必填。remove 和 rename 不要传。查询参数只允许 string。</li></ul>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>参数值。按 JSON 书写，长度不超过 4096 字节。字符串、数字、布尔、对象或数组直接写 JSON 值。等于和不等于时必填；存在、不存在和删除时不要传。旧结构重命名时，该字段是新的参数路径字符串。有序规则重命名使用 NewKey，不要传本字段。</p>
    */
    @SerializedName("Value")
    @Expose
    private String Value;

    /**
    * <p>重命名后的参数路径。最大 128 字符。仅动作为 rename 时必填，不能与原路径相同，也不能互为父子路径。其他动作不要传。</p>
    */
    @SerializedName("NewKey")
    @Expose
    private String NewKey;

    /**
    * <p>是否来自旧结构。true 表示该配置或动作由旧结构转换而来，类型为 unset，可以按旧结构写回。不改变 add 和 set 的执行方式。false 表示调用方直接提交的有序规则。</p>
    */
    @SerializedName("Legacy")
    @Expose
    private Boolean Legacy;

    /**
     * Get <p>动作。取值：</p><ul><li>add：仅当目标不存在时写入</li><li>set：覆盖已有值，不存在则创建</li><li>remove：删除</li><li>rename：重命名<br>与旧接口相同。旧结构的 rename 仅响应 Body 支持，新路径写在 Value。有序规则的 rename 新路径写在 NewKey，不要传 Type 和 Value。</li></ul> 
     * @return Operate <p>动作。取值：</p><ul><li>add：仅当目标不存在时写入</li><li>set：覆盖已有值，不存在则创建</li><li>remove：删除</li><li>rename：重命名<br>与旧接口相同。旧结构的 rename 仅响应 Body 支持，新路径写在 Value。有序规则的 rename 新路径写在 NewKey，不要传 Type 和 Value。</li></ul>
     */
    public String getOperate() {
        return this.Operate;
    }

    /**
     * Set <p>动作。取值：</p><ul><li>add：仅当目标不存在时写入</li><li>set：覆盖已有值，不存在则创建</li><li>remove：删除</li><li>rename：重命名<br>与旧接口相同。旧结构的 rename 仅响应 Body 支持，新路径写在 Value。有序规则的 rename 新路径写在 NewKey，不要传 Type 和 Value。</li></ul>
     * @param Operate <p>动作。取值：</p><ul><li>add：仅当目标不存在时写入</li><li>set：覆盖已有值，不存在则创建</li><li>remove：删除</li><li>rename：重命名<br>与旧接口相同。旧结构的 rename 仅响应 Body 支持，新路径写在 Value。有序规则的 rename 新路径写在 NewKey，不要传 Type 和 Value。</li></ul>
     */
    public void setOperate(String Operate) {
        this.Operate = Operate;
    }

    /**
     * Get <p>参数路径。最大 128 字符。未转义的点号表示分层，反斜杠加点表示键名里的点。不支持数组下标。旧结构中，请求 Body 最多 1 个未转义点号，响应 Body 最多 2 个。有序规则的路径最多 5 段。查询参数不能分层，只允许字母、数字、下划线和中划线。</p> 
     * @return Key <p>参数路径。最大 128 字符。未转义的点号表示分层，反斜杠加点表示键名里的点。不支持数组下标。旧结构中，请求 Body 最多 1 个未转义点号，响应 Body 最多 2 个。有序规则的路径最多 5 段。查询参数不能分层，只允许字母、数字、下划线和中划线。</p>
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set <p>参数路径。最大 128 字符。未转义的点号表示分层，反斜杠加点表示键名里的点。不支持数组下标。旧结构中，请求 Body 最多 1 个未转义点号，响应 Body 最多 2 个。有序规则的路径最多 5 段。查询参数不能分层，只允许字母、数字、下划线和中划线。</p>
     * @param Key <p>参数路径。最大 128 字符。未转义的点号表示分层，反斜杠加点表示键名里的点。不支持数组下标。旧结构中，请求 Body 最多 1 个未转义点号，响应 Body 最多 2 个。有序规则的路径最多 5 段。查询参数不能分层，只允许字母、数字、下划线和中划线。</p>
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get <p>参数类型。取值：</p><ul><li>string：字符串</li><li>number：数字</li><li>boolean：布尔</li><li>json：对象或数组</li><li>unset：仅 Legacy 为 true 的兼容动作使用<br>add 和 set 必填。remove 和 rename 不要传。查询参数只允许 string。</li></ul> 
     * @return Type <p>参数类型。取值：</p><ul><li>string：字符串</li><li>number：数字</li><li>boolean：布尔</li><li>json：对象或数组</li><li>unset：仅 Legacy 为 true 的兼容动作使用<br>add 和 set 必填。remove 和 rename 不要传。查询参数只允许 string。</li></ul>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>参数类型。取值：</p><ul><li>string：字符串</li><li>number：数字</li><li>boolean：布尔</li><li>json：对象或数组</li><li>unset：仅 Legacy 为 true 的兼容动作使用<br>add 和 set 必填。remove 和 rename 不要传。查询参数只允许 string。</li></ul>
     * @param Type <p>参数类型。取值：</p><ul><li>string：字符串</li><li>number：数字</li><li>boolean：布尔</li><li>json：对象或数组</li><li>unset：仅 Legacy 为 true 的兼容动作使用<br>add 和 set 必填。remove 和 rename 不要传。查询参数只允许 string。</li></ul>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>参数值。按 JSON 书写，长度不超过 4096 字节。字符串、数字、布尔、对象或数组直接写 JSON 值。等于和不等于时必填；存在、不存在和删除时不要传。旧结构重命名时，该字段是新的参数路径字符串。有序规则重命名使用 NewKey，不要传本字段。</p> 
     * @return Value <p>参数值。按 JSON 书写，长度不超过 4096 字节。字符串、数字、布尔、对象或数组直接写 JSON 值。等于和不等于时必填；存在、不存在和删除时不要传。旧结构重命名时，该字段是新的参数路径字符串。有序规则重命名使用 NewKey，不要传本字段。</p>
     */
    public String getValue() {
        return this.Value;
    }

    /**
     * Set <p>参数值。按 JSON 书写，长度不超过 4096 字节。字符串、数字、布尔、对象或数组直接写 JSON 值。等于和不等于时必填；存在、不存在和删除时不要传。旧结构重命名时，该字段是新的参数路径字符串。有序规则重命名使用 NewKey，不要传本字段。</p>
     * @param Value <p>参数值。按 JSON 书写，长度不超过 4096 字节。字符串、数字、布尔、对象或数组直接写 JSON 值。等于和不等于时必填；存在、不存在和删除时不要传。旧结构重命名时，该字段是新的参数路径字符串。有序规则重命名使用 NewKey，不要传本字段。</p>
     */
    public void setValue(String Value) {
        this.Value = Value;
    }

    /**
     * Get <p>重命名后的参数路径。最大 128 字符。仅动作为 rename 时必填，不能与原路径相同，也不能互为父子路径。其他动作不要传。</p> 
     * @return NewKey <p>重命名后的参数路径。最大 128 字符。仅动作为 rename 时必填，不能与原路径相同，也不能互为父子路径。其他动作不要传。</p>
     */
    public String getNewKey() {
        return this.NewKey;
    }

    /**
     * Set <p>重命名后的参数路径。最大 128 字符。仅动作为 rename 时必填，不能与原路径相同，也不能互为父子路径。其他动作不要传。</p>
     * @param NewKey <p>重命名后的参数路径。最大 128 字符。仅动作为 rename 时必填，不能与原路径相同，也不能互为父子路径。其他动作不要传。</p>
     */
    public void setNewKey(String NewKey) {
        this.NewKey = NewKey;
    }

    /**
     * Get <p>是否来自旧结构。true 表示该配置或动作由旧结构转换而来，类型为 unset，可以按旧结构写回。不改变 add 和 set 的执行方式。false 表示调用方直接提交的有序规则。</p> 
     * @return Legacy <p>是否来自旧结构。true 表示该配置或动作由旧结构转换而来，类型为 unset，可以按旧结构写回。不改变 add 和 set 的执行方式。false 表示调用方直接提交的有序规则。</p>
     */
    public Boolean getLegacy() {
        return this.Legacy;
    }

    /**
     * Set <p>是否来自旧结构。true 表示该配置或动作由旧结构转换而来，类型为 unset，可以按旧结构写回。不改变 add 和 set 的执行方式。false 表示调用方直接提交的有序规则。</p>
     * @param Legacy <p>是否来自旧结构。true 表示该配置或动作由旧结构转换而来，类型为 unset，可以按旧结构写回。不改变 add 和 set 的执行方式。false 表示调用方直接提交的有序规则。</p>
     */
    public void setLegacy(Boolean Legacy) {
        this.Legacy = Legacy;
    }

    public AIGWLLMParamRewriteAction() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMParamRewriteAction(AIGWLLMParamRewriteAction source) {
        if (source.Operate != null) {
            this.Operate = new String(source.Operate);
        }
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Value != null) {
            this.Value = new String(source.Value);
        }
        if (source.NewKey != null) {
            this.NewKey = new String(source.NewKey);
        }
        if (source.Legacy != null) {
            this.Legacy = new Boolean(source.Legacy);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Operate", this.Operate);
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamSimple(map, prefix + "NewKey", this.NewKey);
        this.setParamSimple(map, prefix + "Legacy", this.Legacy);

    }
}

