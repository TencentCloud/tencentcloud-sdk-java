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
package com.tencentcloudapi.cls.v20201016.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DeliverRule extends AbstractModel {

    /**
    * <p>数据投递范围。</p><p>枚举值：</p><ul><li>1： 历史+新增数据</li><li>2： 自定义时间范围</li><li>3： 仅新增</li></ul>
    */
    @SerializedName("DataScope")
    @Expose
    private Long DataScope;

    /**
    * <p>开始时间</p><p>单位：秒级时间戳</p><p>DataScope为1、2时必填；DataScope为3时不填写</p>
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * <p>结束时间，不填则持续投递</p><p>单位：秒级时间戳</p><p>DataScope为2时必填；DataScope为1、3时不填写</p>
    */
    @SerializedName("EndTime")
    @Expose
    private Long EndTime;

    /**
     * Get <p>数据投递范围。</p><p>枚举值：</p><ul><li>1： 历史+新增数据</li><li>2： 自定义时间范围</li><li>3： 仅新增</li></ul> 
     * @return DataScope <p>数据投递范围。</p><p>枚举值：</p><ul><li>1： 历史+新增数据</li><li>2： 自定义时间范围</li><li>3： 仅新增</li></ul>
     */
    public Long getDataScope() {
        return this.DataScope;
    }

    /**
     * Set <p>数据投递范围。</p><p>枚举值：</p><ul><li>1： 历史+新增数据</li><li>2： 自定义时间范围</li><li>3： 仅新增</li></ul>
     * @param DataScope <p>数据投递范围。</p><p>枚举值：</p><ul><li>1： 历史+新增数据</li><li>2： 自定义时间范围</li><li>3： 仅新增</li></ul>
     */
    public void setDataScope(Long DataScope) {
        this.DataScope = DataScope;
    }

    /**
     * Get <p>开始时间</p><p>单位：秒级时间戳</p><p>DataScope为1、2时必填；DataScope为3时不填写</p> 
     * @return StartTime <p>开始时间</p><p>单位：秒级时间戳</p><p>DataScope为1、2时必填；DataScope为3时不填写</p>
     */
    public Long getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>开始时间</p><p>单位：秒级时间戳</p><p>DataScope为1、2时必填；DataScope为3时不填写</p>
     * @param StartTime <p>开始时间</p><p>单位：秒级时间戳</p><p>DataScope为1、2时必填；DataScope为3时不填写</p>
     */
    public void setStartTime(Long StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>结束时间，不填则持续投递</p><p>单位：秒级时间戳</p><p>DataScope为2时必填；DataScope为1、3时不填写</p> 
     * @return EndTime <p>结束时间，不填则持续投递</p><p>单位：秒级时间戳</p><p>DataScope为2时必填；DataScope为1、3时不填写</p>
     */
    public Long getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>结束时间，不填则持续投递</p><p>单位：秒级时间戳</p><p>DataScope为2时必填；DataScope为1、3时不填写</p>
     * @param EndTime <p>结束时间，不填则持续投递</p><p>单位：秒级时间戳</p><p>DataScope为2时必填；DataScope为1、3时不填写</p>
     */
    public void setEndTime(Long EndTime) {
        this.EndTime = EndTime;
    }

    public DeliverRule() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeliverRule(DeliverRule source) {
        if (source.DataScope != null) {
            this.DataScope = new Long(source.DataScope);
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new Long(source.EndTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DataScope", this.DataScope);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);

    }
}

