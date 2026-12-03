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
package com.tencentcloudapi.mps.v20190612.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeSnapshotByTimeOffsetTemplatesRequest extends AbstractModel {

    /**
    * <p>指定时间点截图模板唯一标识过滤条件，数组长度限制：100。</p>
    */
    @SerializedName("Definitions")
    @Expose
    private Long [] Definitions;

    /**
    * <p>分页偏移量，默认值：0。</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>返回记录条数，默认值：10，最大值：100。</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>模板类型过滤条件，可选值：</p><li>Preset：系统预置模板；</li><li>Custom：用户自定义模板。</li>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>指定时间点截图模板标识过滤条件，长度限制：64 个字符。</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
     * Get <p>指定时间点截图模板唯一标识过滤条件，数组长度限制：100。</p> 
     * @return Definitions <p>指定时间点截图模板唯一标识过滤条件，数组长度限制：100。</p>
     */
    public Long [] getDefinitions() {
        return this.Definitions;
    }

    /**
     * Set <p>指定时间点截图模板唯一标识过滤条件，数组长度限制：100。</p>
     * @param Definitions <p>指定时间点截图模板唯一标识过滤条件，数组长度限制：100。</p>
     */
    public void setDefinitions(Long [] Definitions) {
        this.Definitions = Definitions;
    }

    /**
     * Get <p>分页偏移量，默认值：0。</p> 
     * @return Offset <p>分页偏移量，默认值：0。</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页偏移量，默认值：0。</p>
     * @param Offset <p>分页偏移量，默认值：0。</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>返回记录条数，默认值：10，最大值：100。</p> 
     * @return Limit <p>返回记录条数，默认值：10，最大值：100。</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>返回记录条数，默认值：10，最大值：100。</p>
     * @param Limit <p>返回记录条数，默认值：10，最大值：100。</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>模板类型过滤条件，可选值：</p><li>Preset：系统预置模板；</li><li>Custom：用户自定义模板。</li> 
     * @return Type <p>模板类型过滤条件，可选值：</p><li>Preset：系统预置模板；</li><li>Custom：用户自定义模板。</li>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>模板类型过滤条件，可选值：</p><li>Preset：系统预置模板；</li><li>Custom：用户自定义模板。</li>
     * @param Type <p>模板类型过滤条件，可选值：</p><li>Preset：系统预置模板；</li><li>Custom：用户自定义模板。</li>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>指定时间点截图模板标识过滤条件，长度限制：64 个字符。</p> 
     * @return Name <p>指定时间点截图模板标识过滤条件，长度限制：64 个字符。</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>指定时间点截图模板标识过滤条件，长度限制：64 个字符。</p>
     * @param Name <p>指定时间点截图模板标识过滤条件，长度限制：64 个字符。</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    public DescribeSnapshotByTimeOffsetTemplatesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeSnapshotByTimeOffsetTemplatesRequest(DescribeSnapshotByTimeOffsetTemplatesRequest source) {
        if (source.Definitions != null) {
            this.Definitions = new Long[source.Definitions.length];
            for (int i = 0; i < source.Definitions.length; i++) {
                this.Definitions[i] = new Long(source.Definitions[i]);
            }
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "Definitions.", this.Definitions);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Name", this.Name);

    }
}

