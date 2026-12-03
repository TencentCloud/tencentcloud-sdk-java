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
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class URLNormalizationParameters extends AbstractModel {

    /**
    * <p>是否开启 URL 规范化。</p><p>枚举值：</p><ul><li>on： 开启 URL 规范化。</li><li>off： 关闭 URL 规范化。</li></ul><p>开启后，客户端请求到达边缘节点时按 RFC-3986 规范化；规则引擎、缓存刷新预热、安全防护等均基于规范化后的 URL。对客户端接入与回源请求双向生效。Token 鉴权计算仍使用规范化前的 URL。当 Switch 取值为 on 时，需要设置 URL 规范化的行为（是否开启反斜杠规范为正斜杠 ConvertBackslashesToForwardSlashes、是否开启合并连续正斜杠 CollapseConsecutiveSlashes、请求参数是否开启百分比编码 PercentEncodeRequestParams）。</p>
    */
    @SerializedName("Switch")
    @Expose
    private String Switch;

    /**
    * <p>是否开启反斜杠规范为正斜杠。</p><p>枚举值：</p><ul><li>on： 开启反斜杠规范为正斜杠。</li><li>off： 不开启反斜杠规范为正斜杠。</li></ul><p>默认值：off</p><p>该字段属于 URL 规范化的行为，若您需要开启反斜杠规范为正斜杠，则需要打开 URL 规范化开关，即 Switch 取值为 on。</p>
    */
    @SerializedName("ConvertBackslashesToForwardSlashes")
    @Expose
    private String ConvertBackslashesToForwardSlashes;

    /**
    * <p>是否开启合并连续正斜杠。</p><p>枚举值：</p><ul><li>on： 表示开启合并连续正斜杠。</li><li>off： 表示不开启合并连续正斜杠。</li></ul><p>默认值：off</p><p>该字段属于 URL 规范化的行为，若您需要开启合并连续正斜杠，则需要打开 URL 规范化开关，即 Switch 取值为 on。</p>
    */
    @SerializedName("CollapseConsecutiveSlashes")
    @Expose
    private String CollapseConsecutiveSlashes;

    /**
    * <p>请求参数是否开启百分比编码。</p><p>枚举值：</p><ul><li>on： 请求参数开启百分比编码。</li><li>off： 请求参数不开启百分比编码。</li></ul><p>默认值：off</p><p>该字段属于 URL 规范化的行为，若您需要请求参数开启百分比编码，则需要打开 URL 规范化开关，即 Switch 取值为 on。</p>
    */
    @SerializedName("PercentEncodeRequestParams")
    @Expose
    private String PercentEncodeRequestParams;

    /**
     * Get <p>是否开启 URL 规范化。</p><p>枚举值：</p><ul><li>on： 开启 URL 规范化。</li><li>off： 关闭 URL 规范化。</li></ul><p>开启后，客户端请求到达边缘节点时按 RFC-3986 规范化；规则引擎、缓存刷新预热、安全防护等均基于规范化后的 URL。对客户端接入与回源请求双向生效。Token 鉴权计算仍使用规范化前的 URL。当 Switch 取值为 on 时，需要设置 URL 规范化的行为（是否开启反斜杠规范为正斜杠 ConvertBackslashesToForwardSlashes、是否开启合并连续正斜杠 CollapseConsecutiveSlashes、请求参数是否开启百分比编码 PercentEncodeRequestParams）。</p> 
     * @return Switch <p>是否开启 URL 规范化。</p><p>枚举值：</p><ul><li>on： 开启 URL 规范化。</li><li>off： 关闭 URL 规范化。</li></ul><p>开启后，客户端请求到达边缘节点时按 RFC-3986 规范化；规则引擎、缓存刷新预热、安全防护等均基于规范化后的 URL。对客户端接入与回源请求双向生效。Token 鉴权计算仍使用规范化前的 URL。当 Switch 取值为 on 时，需要设置 URL 规范化的行为（是否开启反斜杠规范为正斜杠 ConvertBackslashesToForwardSlashes、是否开启合并连续正斜杠 CollapseConsecutiveSlashes、请求参数是否开启百分比编码 PercentEncodeRequestParams）。</p>
     */
    public String getSwitch() {
        return this.Switch;
    }

    /**
     * Set <p>是否开启 URL 规范化。</p><p>枚举值：</p><ul><li>on： 开启 URL 规范化。</li><li>off： 关闭 URL 规范化。</li></ul><p>开启后，客户端请求到达边缘节点时按 RFC-3986 规范化；规则引擎、缓存刷新预热、安全防护等均基于规范化后的 URL。对客户端接入与回源请求双向生效。Token 鉴权计算仍使用规范化前的 URL。当 Switch 取值为 on 时，需要设置 URL 规范化的行为（是否开启反斜杠规范为正斜杠 ConvertBackslashesToForwardSlashes、是否开启合并连续正斜杠 CollapseConsecutiveSlashes、请求参数是否开启百分比编码 PercentEncodeRequestParams）。</p>
     * @param Switch <p>是否开启 URL 规范化。</p><p>枚举值：</p><ul><li>on： 开启 URL 规范化。</li><li>off： 关闭 URL 规范化。</li></ul><p>开启后，客户端请求到达边缘节点时按 RFC-3986 规范化；规则引擎、缓存刷新预热、安全防护等均基于规范化后的 URL。对客户端接入与回源请求双向生效。Token 鉴权计算仍使用规范化前的 URL。当 Switch 取值为 on 时，需要设置 URL 规范化的行为（是否开启反斜杠规范为正斜杠 ConvertBackslashesToForwardSlashes、是否开启合并连续正斜杠 CollapseConsecutiveSlashes、请求参数是否开启百分比编码 PercentEncodeRequestParams）。</p>
     */
    public void setSwitch(String Switch) {
        this.Switch = Switch;
    }

    /**
     * Get <p>是否开启反斜杠规范为正斜杠。</p><p>枚举值：</p><ul><li>on： 开启反斜杠规范为正斜杠。</li><li>off： 不开启反斜杠规范为正斜杠。</li></ul><p>默认值：off</p><p>该字段属于 URL 规范化的行为，若您需要开启反斜杠规范为正斜杠，则需要打开 URL 规范化开关，即 Switch 取值为 on。</p> 
     * @return ConvertBackslashesToForwardSlashes <p>是否开启反斜杠规范为正斜杠。</p><p>枚举值：</p><ul><li>on： 开启反斜杠规范为正斜杠。</li><li>off： 不开启反斜杠规范为正斜杠。</li></ul><p>默认值：off</p><p>该字段属于 URL 规范化的行为，若您需要开启反斜杠规范为正斜杠，则需要打开 URL 规范化开关，即 Switch 取值为 on。</p>
     */
    public String getConvertBackslashesToForwardSlashes() {
        return this.ConvertBackslashesToForwardSlashes;
    }

    /**
     * Set <p>是否开启反斜杠规范为正斜杠。</p><p>枚举值：</p><ul><li>on： 开启反斜杠规范为正斜杠。</li><li>off： 不开启反斜杠规范为正斜杠。</li></ul><p>默认值：off</p><p>该字段属于 URL 规范化的行为，若您需要开启反斜杠规范为正斜杠，则需要打开 URL 规范化开关，即 Switch 取值为 on。</p>
     * @param ConvertBackslashesToForwardSlashes <p>是否开启反斜杠规范为正斜杠。</p><p>枚举值：</p><ul><li>on： 开启反斜杠规范为正斜杠。</li><li>off： 不开启反斜杠规范为正斜杠。</li></ul><p>默认值：off</p><p>该字段属于 URL 规范化的行为，若您需要开启反斜杠规范为正斜杠，则需要打开 URL 规范化开关，即 Switch 取值为 on。</p>
     */
    public void setConvertBackslashesToForwardSlashes(String ConvertBackslashesToForwardSlashes) {
        this.ConvertBackslashesToForwardSlashes = ConvertBackslashesToForwardSlashes;
    }

    /**
     * Get <p>是否开启合并连续正斜杠。</p><p>枚举值：</p><ul><li>on： 表示开启合并连续正斜杠。</li><li>off： 表示不开启合并连续正斜杠。</li></ul><p>默认值：off</p><p>该字段属于 URL 规范化的行为，若您需要开启合并连续正斜杠，则需要打开 URL 规范化开关，即 Switch 取值为 on。</p> 
     * @return CollapseConsecutiveSlashes <p>是否开启合并连续正斜杠。</p><p>枚举值：</p><ul><li>on： 表示开启合并连续正斜杠。</li><li>off： 表示不开启合并连续正斜杠。</li></ul><p>默认值：off</p><p>该字段属于 URL 规范化的行为，若您需要开启合并连续正斜杠，则需要打开 URL 规范化开关，即 Switch 取值为 on。</p>
     */
    public String getCollapseConsecutiveSlashes() {
        return this.CollapseConsecutiveSlashes;
    }

    /**
     * Set <p>是否开启合并连续正斜杠。</p><p>枚举值：</p><ul><li>on： 表示开启合并连续正斜杠。</li><li>off： 表示不开启合并连续正斜杠。</li></ul><p>默认值：off</p><p>该字段属于 URL 规范化的行为，若您需要开启合并连续正斜杠，则需要打开 URL 规范化开关，即 Switch 取值为 on。</p>
     * @param CollapseConsecutiveSlashes <p>是否开启合并连续正斜杠。</p><p>枚举值：</p><ul><li>on： 表示开启合并连续正斜杠。</li><li>off： 表示不开启合并连续正斜杠。</li></ul><p>默认值：off</p><p>该字段属于 URL 规范化的行为，若您需要开启合并连续正斜杠，则需要打开 URL 规范化开关，即 Switch 取值为 on。</p>
     */
    public void setCollapseConsecutiveSlashes(String CollapseConsecutiveSlashes) {
        this.CollapseConsecutiveSlashes = CollapseConsecutiveSlashes;
    }

    /**
     * Get <p>请求参数是否开启百分比编码。</p><p>枚举值：</p><ul><li>on： 请求参数开启百分比编码。</li><li>off： 请求参数不开启百分比编码。</li></ul><p>默认值：off</p><p>该字段属于 URL 规范化的行为，若您需要请求参数开启百分比编码，则需要打开 URL 规范化开关，即 Switch 取值为 on。</p> 
     * @return PercentEncodeRequestParams <p>请求参数是否开启百分比编码。</p><p>枚举值：</p><ul><li>on： 请求参数开启百分比编码。</li><li>off： 请求参数不开启百分比编码。</li></ul><p>默认值：off</p><p>该字段属于 URL 规范化的行为，若您需要请求参数开启百分比编码，则需要打开 URL 规范化开关，即 Switch 取值为 on。</p>
     */
    public String getPercentEncodeRequestParams() {
        return this.PercentEncodeRequestParams;
    }

    /**
     * Set <p>请求参数是否开启百分比编码。</p><p>枚举值：</p><ul><li>on： 请求参数开启百分比编码。</li><li>off： 请求参数不开启百分比编码。</li></ul><p>默认值：off</p><p>该字段属于 URL 规范化的行为，若您需要请求参数开启百分比编码，则需要打开 URL 规范化开关，即 Switch 取值为 on。</p>
     * @param PercentEncodeRequestParams <p>请求参数是否开启百分比编码。</p><p>枚举值：</p><ul><li>on： 请求参数开启百分比编码。</li><li>off： 请求参数不开启百分比编码。</li></ul><p>默认值：off</p><p>该字段属于 URL 规范化的行为，若您需要请求参数开启百分比编码，则需要打开 URL 规范化开关，即 Switch 取值为 on。</p>
     */
    public void setPercentEncodeRequestParams(String PercentEncodeRequestParams) {
        this.PercentEncodeRequestParams = PercentEncodeRequestParams;
    }

    public URLNormalizationParameters() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public URLNormalizationParameters(URLNormalizationParameters source) {
        if (source.Switch != null) {
            this.Switch = new String(source.Switch);
        }
        if (source.ConvertBackslashesToForwardSlashes != null) {
            this.ConvertBackslashesToForwardSlashes = new String(source.ConvertBackslashesToForwardSlashes);
        }
        if (source.CollapseConsecutiveSlashes != null) {
            this.CollapseConsecutiveSlashes = new String(source.CollapseConsecutiveSlashes);
        }
        if (source.PercentEncodeRequestParams != null) {
            this.PercentEncodeRequestParams = new String(source.PercentEncodeRequestParams);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Switch", this.Switch);
        this.setParamSimple(map, prefix + "ConvertBackslashesToForwardSlashes", this.ConvertBackslashesToForwardSlashes);
        this.setParamSimple(map, prefix + "CollapseConsecutiveSlashes", this.CollapseConsecutiveSlashes);
        this.setParamSimple(map, prefix + "PercentEncodeRequestParams", this.PercentEncodeRequestParams);

    }
}

