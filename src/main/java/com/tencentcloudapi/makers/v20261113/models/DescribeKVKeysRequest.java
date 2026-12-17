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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeKVKeysRequest extends AbstractModel {

    /**
    * <p>站点 ID，须显式指定，至少包含一个非空白字符</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>该站点下的 KV 命名空间 ID，至少包含一个非空白字符</p>
    */
    @SerializedName("NamespaceId")
    @Expose
    private String NamespaceId;

    /**
    * <p>按键前缀过滤，不过滤时省略。提供时为 1–512 字节 UTF-8 文本，保留空格，不允许 C0/C1 控制字符（含 DEL）或未配对的 UTF-16 代理项</p>
    */
    @SerializedName("Prefix")
    @Expose
    private String Prefix;

    /**
    * <p>不透明分页游标，1–4096 字节 UTF-8 文本，不允许未配对的 UTF-16 代理项。首页省略；后续页原样传入上页非空的 NextCursor，不要传空字符串</p>
    */
    @SerializedName("Cursor")
    @Expose
    private String Cursor;

    /**
    * <p>每页最多返回的键数；省略时为 20；范围 1–1000</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get <p>站点 ID，须显式指定，至少包含一个非空白字符</p> 
     * @return ZoneId <p>站点 ID，须显式指定，至少包含一个非空白字符</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>站点 ID，须显式指定，至少包含一个非空白字符</p>
     * @param ZoneId <p>站点 ID，须显式指定，至少包含一个非空白字符</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>该站点下的 KV 命名空间 ID，至少包含一个非空白字符</p> 
     * @return NamespaceId <p>该站点下的 KV 命名空间 ID，至少包含一个非空白字符</p>
     */
    public String getNamespaceId() {
        return this.NamespaceId;
    }

    /**
     * Set <p>该站点下的 KV 命名空间 ID，至少包含一个非空白字符</p>
     * @param NamespaceId <p>该站点下的 KV 命名空间 ID，至少包含一个非空白字符</p>
     */
    public void setNamespaceId(String NamespaceId) {
        this.NamespaceId = NamespaceId;
    }

    /**
     * Get <p>按键前缀过滤，不过滤时省略。提供时为 1–512 字节 UTF-8 文本，保留空格，不允许 C0/C1 控制字符（含 DEL）或未配对的 UTF-16 代理项</p> 
     * @return Prefix <p>按键前缀过滤，不过滤时省略。提供时为 1–512 字节 UTF-8 文本，保留空格，不允许 C0/C1 控制字符（含 DEL）或未配对的 UTF-16 代理项</p>
     */
    public String getPrefix() {
        return this.Prefix;
    }

    /**
     * Set <p>按键前缀过滤，不过滤时省略。提供时为 1–512 字节 UTF-8 文本，保留空格，不允许 C0/C1 控制字符（含 DEL）或未配对的 UTF-16 代理项</p>
     * @param Prefix <p>按键前缀过滤，不过滤时省略。提供时为 1–512 字节 UTF-8 文本，保留空格，不允许 C0/C1 控制字符（含 DEL）或未配对的 UTF-16 代理项</p>
     */
    public void setPrefix(String Prefix) {
        this.Prefix = Prefix;
    }

    /**
     * Get <p>不透明分页游标，1–4096 字节 UTF-8 文本，不允许未配对的 UTF-16 代理项。首页省略；后续页原样传入上页非空的 NextCursor，不要传空字符串</p> 
     * @return Cursor <p>不透明分页游标，1–4096 字节 UTF-8 文本，不允许未配对的 UTF-16 代理项。首页省略；后续页原样传入上页非空的 NextCursor，不要传空字符串</p>
     */
    public String getCursor() {
        return this.Cursor;
    }

    /**
     * Set <p>不透明分页游标，1–4096 字节 UTF-8 文本，不允许未配对的 UTF-16 代理项。首页省略；后续页原样传入上页非空的 NextCursor，不要传空字符串</p>
     * @param Cursor <p>不透明分页游标，1–4096 字节 UTF-8 文本，不允许未配对的 UTF-16 代理项。首页省略；后续页原样传入上页非空的 NextCursor，不要传空字符串</p>
     */
    public void setCursor(String Cursor) {
        this.Cursor = Cursor;
    }

    /**
     * Get <p>每页最多返回的键数；省略时为 20；范围 1–1000</p> 
     * @return Limit <p>每页最多返回的键数；省略时为 20；范围 1–1000</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>每页最多返回的键数；省略时为 20；范围 1–1000</p>
     * @param Limit <p>每页最多返回的键数；省略时为 20；范围 1–1000</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeKVKeysRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeKVKeysRequest(DescribeKVKeysRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.NamespaceId != null) {
            this.NamespaceId = new String(source.NamespaceId);
        }
        if (source.Prefix != null) {
            this.Prefix = new String(source.Prefix);
        }
        if (source.Cursor != null) {
            this.Cursor = new String(source.Cursor);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "NamespaceId", this.NamespaceId);
        this.setParamSimple(map, prefix + "Prefix", this.Prefix);
        this.setParamSimple(map, prefix + "Cursor", this.Cursor);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

