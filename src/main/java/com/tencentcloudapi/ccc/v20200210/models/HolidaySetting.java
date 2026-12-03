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
package com.tencentcloudapi.ccc.v20200210.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class HolidaySetting extends AbstractModel {

    /**
    * <p>节假日国家，支持下面18个国家和地区。此参数不支持中国大陆，中国大陆节假日直接使用（AvailableWorkTimeConfig参数）。</p><p>枚举值：</p><ul><li>VN： 越南</li><li>SG： 新加坡</li><li>NG： 尼日利亚</li><li>HK： 中国香港</li><li>KR： 韩国</li><li>PT： 葡萄牙</li><li>TH： 泰国</li><li>ID： 印尼</li><li>SA： 沙特阿拉伯</li><li>MO： 中国澳门</li><li>MX： 墨西哥</li><li>ES： 西班牙</li><li>MY： 马来西亚</li><li>PH： 菲律宾</li><li>EG： 埃及</li><li>JP： 日本</li><li>BR： 巴西</li></ul>
    */
    @SerializedName("Country")
    @Expose
    private String Country;

    /**
    * <p>节假日策略</p><p>枚举值：</p><ul><li>asIs： 不区分节假日，节假日按普通工作时段判断（默认）</li><li>skip： 节假日整天不工作 / 不外呼</li><li>custom： 自定义节假日外呼时段，改用HolidayTimeRanges这套独立时段</li></ul>
    */
    @SerializedName("Policy")
    @Expose
    private String Policy;

    /**
    * <p>节假日专用时段，仅 policy=custom 生效，最多 10 段</p>
    */
    @SerializedName("HolidayTimeRanges")
    @Expose
    private TimeRange [] HolidayTimeRanges;

    /**
    * <p>是否启用自定义节假日</p>
    */
    @SerializedName("CustomHolidayEnabled")
    @Expose
    private Boolean CustomHolidayEnabled;

    /**
    * <p>自定义节假日日期区间（含首尾），格式 2006-01-02，最多 50 段</p>
    */
    @SerializedName("CustomHolidays")
    @Expose
    private DateRange [] CustomHolidays;

    /**
     * Get <p>节假日国家，支持下面18个国家和地区。此参数不支持中国大陆，中国大陆节假日直接使用（AvailableWorkTimeConfig参数）。</p><p>枚举值：</p><ul><li>VN： 越南</li><li>SG： 新加坡</li><li>NG： 尼日利亚</li><li>HK： 中国香港</li><li>KR： 韩国</li><li>PT： 葡萄牙</li><li>TH： 泰国</li><li>ID： 印尼</li><li>SA： 沙特阿拉伯</li><li>MO： 中国澳门</li><li>MX： 墨西哥</li><li>ES： 西班牙</li><li>MY： 马来西亚</li><li>PH： 菲律宾</li><li>EG： 埃及</li><li>JP： 日本</li><li>BR： 巴西</li></ul> 
     * @return Country <p>节假日国家，支持下面18个国家和地区。此参数不支持中国大陆，中国大陆节假日直接使用（AvailableWorkTimeConfig参数）。</p><p>枚举值：</p><ul><li>VN： 越南</li><li>SG： 新加坡</li><li>NG： 尼日利亚</li><li>HK： 中国香港</li><li>KR： 韩国</li><li>PT： 葡萄牙</li><li>TH： 泰国</li><li>ID： 印尼</li><li>SA： 沙特阿拉伯</li><li>MO： 中国澳门</li><li>MX： 墨西哥</li><li>ES： 西班牙</li><li>MY： 马来西亚</li><li>PH： 菲律宾</li><li>EG： 埃及</li><li>JP： 日本</li><li>BR： 巴西</li></ul>
     */
    public String getCountry() {
        return this.Country;
    }

    /**
     * Set <p>节假日国家，支持下面18个国家和地区。此参数不支持中国大陆，中国大陆节假日直接使用（AvailableWorkTimeConfig参数）。</p><p>枚举值：</p><ul><li>VN： 越南</li><li>SG： 新加坡</li><li>NG： 尼日利亚</li><li>HK： 中国香港</li><li>KR： 韩国</li><li>PT： 葡萄牙</li><li>TH： 泰国</li><li>ID： 印尼</li><li>SA： 沙特阿拉伯</li><li>MO： 中国澳门</li><li>MX： 墨西哥</li><li>ES： 西班牙</li><li>MY： 马来西亚</li><li>PH： 菲律宾</li><li>EG： 埃及</li><li>JP： 日本</li><li>BR： 巴西</li></ul>
     * @param Country <p>节假日国家，支持下面18个国家和地区。此参数不支持中国大陆，中国大陆节假日直接使用（AvailableWorkTimeConfig参数）。</p><p>枚举值：</p><ul><li>VN： 越南</li><li>SG： 新加坡</li><li>NG： 尼日利亚</li><li>HK： 中国香港</li><li>KR： 韩国</li><li>PT： 葡萄牙</li><li>TH： 泰国</li><li>ID： 印尼</li><li>SA： 沙特阿拉伯</li><li>MO： 中国澳门</li><li>MX： 墨西哥</li><li>ES： 西班牙</li><li>MY： 马来西亚</li><li>PH： 菲律宾</li><li>EG： 埃及</li><li>JP： 日本</li><li>BR： 巴西</li></ul>
     */
    public void setCountry(String Country) {
        this.Country = Country;
    }

    /**
     * Get <p>节假日策略</p><p>枚举值：</p><ul><li>asIs： 不区分节假日，节假日按普通工作时段判断（默认）</li><li>skip： 节假日整天不工作 / 不外呼</li><li>custom： 自定义节假日外呼时段，改用HolidayTimeRanges这套独立时段</li></ul> 
     * @return Policy <p>节假日策略</p><p>枚举值：</p><ul><li>asIs： 不区分节假日，节假日按普通工作时段判断（默认）</li><li>skip： 节假日整天不工作 / 不外呼</li><li>custom： 自定义节假日外呼时段，改用HolidayTimeRanges这套独立时段</li></ul>
     */
    public String getPolicy() {
        return this.Policy;
    }

    /**
     * Set <p>节假日策略</p><p>枚举值：</p><ul><li>asIs： 不区分节假日，节假日按普通工作时段判断（默认）</li><li>skip： 节假日整天不工作 / 不外呼</li><li>custom： 自定义节假日外呼时段，改用HolidayTimeRanges这套独立时段</li></ul>
     * @param Policy <p>节假日策略</p><p>枚举值：</p><ul><li>asIs： 不区分节假日，节假日按普通工作时段判断（默认）</li><li>skip： 节假日整天不工作 / 不外呼</li><li>custom： 自定义节假日外呼时段，改用HolidayTimeRanges这套独立时段</li></ul>
     */
    public void setPolicy(String Policy) {
        this.Policy = Policy;
    }

    /**
     * Get <p>节假日专用时段，仅 policy=custom 生效，最多 10 段</p> 
     * @return HolidayTimeRanges <p>节假日专用时段，仅 policy=custom 生效，最多 10 段</p>
     */
    public TimeRange [] getHolidayTimeRanges() {
        return this.HolidayTimeRanges;
    }

    /**
     * Set <p>节假日专用时段，仅 policy=custom 生效，最多 10 段</p>
     * @param HolidayTimeRanges <p>节假日专用时段，仅 policy=custom 生效，最多 10 段</p>
     */
    public void setHolidayTimeRanges(TimeRange [] HolidayTimeRanges) {
        this.HolidayTimeRanges = HolidayTimeRanges;
    }

    /**
     * Get <p>是否启用自定义节假日</p> 
     * @return CustomHolidayEnabled <p>是否启用自定义节假日</p>
     */
    public Boolean getCustomHolidayEnabled() {
        return this.CustomHolidayEnabled;
    }

    /**
     * Set <p>是否启用自定义节假日</p>
     * @param CustomHolidayEnabled <p>是否启用自定义节假日</p>
     */
    public void setCustomHolidayEnabled(Boolean CustomHolidayEnabled) {
        this.CustomHolidayEnabled = CustomHolidayEnabled;
    }

    /**
     * Get <p>自定义节假日日期区间（含首尾），格式 2006-01-02，最多 50 段</p> 
     * @return CustomHolidays <p>自定义节假日日期区间（含首尾），格式 2006-01-02，最多 50 段</p>
     */
    public DateRange [] getCustomHolidays() {
        return this.CustomHolidays;
    }

    /**
     * Set <p>自定义节假日日期区间（含首尾），格式 2006-01-02，最多 50 段</p>
     * @param CustomHolidays <p>自定义节假日日期区间（含首尾），格式 2006-01-02，最多 50 段</p>
     */
    public void setCustomHolidays(DateRange [] CustomHolidays) {
        this.CustomHolidays = CustomHolidays;
    }

    public HolidaySetting() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public HolidaySetting(HolidaySetting source) {
        if (source.Country != null) {
            this.Country = new String(source.Country);
        }
        if (source.Policy != null) {
            this.Policy = new String(source.Policy);
        }
        if (source.HolidayTimeRanges != null) {
            this.HolidayTimeRanges = new TimeRange[source.HolidayTimeRanges.length];
            for (int i = 0; i < source.HolidayTimeRanges.length; i++) {
                this.HolidayTimeRanges[i] = new TimeRange(source.HolidayTimeRanges[i]);
            }
        }
        if (source.CustomHolidayEnabled != null) {
            this.CustomHolidayEnabled = new Boolean(source.CustomHolidayEnabled);
        }
        if (source.CustomHolidays != null) {
            this.CustomHolidays = new DateRange[source.CustomHolidays.length];
            for (int i = 0; i < source.CustomHolidays.length; i++) {
                this.CustomHolidays[i] = new DateRange(source.CustomHolidays[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Country", this.Country);
        this.setParamSimple(map, prefix + "Policy", this.Policy);
        this.setParamArrayObj(map, prefix + "HolidayTimeRanges.", this.HolidayTimeRanges);
        this.setParamSimple(map, prefix + "CustomHolidayEnabled", this.CustomHolidayEnabled);
        this.setParamArrayObj(map, prefix + "CustomHolidays.", this.CustomHolidays);

    }
}

