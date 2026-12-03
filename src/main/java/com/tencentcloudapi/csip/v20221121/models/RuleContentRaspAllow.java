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

public class RuleContentRaspAllow extends AbstractModel {

    /**
    * <p>加白方式</p><p>枚举值：</p><ul><li>0： 恶意特征加白</li><li>1： 请求URL加白</li><li>2： IP/URL阻断（暂不支持）</li></ul>
    */
    @SerializedName("FilterType")
    @Expose
    private Long FilterType;

    /**
    * <p>匹配模式</p><p>枚举值：</p><ul><li>0： 完全匹配</li><li>1： 前缀匹配</li><li>2： 后缀匹配</li><li>4： 任意匹配</li><li>5： 部分匹配</li><li>6： 正则匹配</li></ul>
    */
    @SerializedName("MatchMode")
    @Expose
    private Long MatchMode;

    /**
    * <p>匹配内容</p>
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
    * <p>攻击类型id</p>
    */
    @SerializedName("AttackType")
    @Expose
    private String AttackType;

    /**
    * <p>来源 IP，IP/IP段，支持ipv4，多个用英文;隔开</p>
    */
    @SerializedName("IP")
    @Expose
    private String IP;

    /**
     * Get <p>加白方式</p><p>枚举值：</p><ul><li>0： 恶意特征加白</li><li>1： 请求URL加白</li><li>2： IP/URL阻断（暂不支持）</li></ul> 
     * @return FilterType <p>加白方式</p><p>枚举值：</p><ul><li>0： 恶意特征加白</li><li>1： 请求URL加白</li><li>2： IP/URL阻断（暂不支持）</li></ul>
     */
    public Long getFilterType() {
        return this.FilterType;
    }

    /**
     * Set <p>加白方式</p><p>枚举值：</p><ul><li>0： 恶意特征加白</li><li>1： 请求URL加白</li><li>2： IP/URL阻断（暂不支持）</li></ul>
     * @param FilterType <p>加白方式</p><p>枚举值：</p><ul><li>0： 恶意特征加白</li><li>1： 请求URL加白</li><li>2： IP/URL阻断（暂不支持）</li></ul>
     */
    public void setFilterType(Long FilterType) {
        this.FilterType = FilterType;
    }

    /**
     * Get <p>匹配模式</p><p>枚举值：</p><ul><li>0： 完全匹配</li><li>1： 前缀匹配</li><li>2： 后缀匹配</li><li>4： 任意匹配</li><li>5： 部分匹配</li><li>6： 正则匹配</li></ul> 
     * @return MatchMode <p>匹配模式</p><p>枚举值：</p><ul><li>0： 完全匹配</li><li>1： 前缀匹配</li><li>2： 后缀匹配</li><li>4： 任意匹配</li><li>5： 部分匹配</li><li>6： 正则匹配</li></ul>
     */
    public Long getMatchMode() {
        return this.MatchMode;
    }

    /**
     * Set <p>匹配模式</p><p>枚举值：</p><ul><li>0： 完全匹配</li><li>1： 前缀匹配</li><li>2： 后缀匹配</li><li>4： 任意匹配</li><li>5： 部分匹配</li><li>6： 正则匹配</li></ul>
     * @param MatchMode <p>匹配模式</p><p>枚举值：</p><ul><li>0： 完全匹配</li><li>1： 前缀匹配</li><li>2： 后缀匹配</li><li>4： 任意匹配</li><li>5： 部分匹配</li><li>6： 正则匹配</li></ul>
     */
    public void setMatchMode(Long MatchMode) {
        this.MatchMode = MatchMode;
    }

    /**
     * Get <p>匹配内容</p> 
     * @return Content <p>匹配内容</p>
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set <p>匹配内容</p>
     * @param Content <p>匹配内容</p>
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    /**
     * Get <p>攻击类型id</p> 
     * @return AttackType <p>攻击类型id</p>
     */
    public String getAttackType() {
        return this.AttackType;
    }

    /**
     * Set <p>攻击类型id</p>
     * @param AttackType <p>攻击类型id</p>
     */
    public void setAttackType(String AttackType) {
        this.AttackType = AttackType;
    }

    /**
     * Get <p>来源 IP，IP/IP段，支持ipv4，多个用英文;隔开</p> 
     * @return IP <p>来源 IP，IP/IP段，支持ipv4，多个用英文;隔开</p>
     */
    public String getIP() {
        return this.IP;
    }

    /**
     * Set <p>来源 IP，IP/IP段，支持ipv4，多个用英文;隔开</p>
     * @param IP <p>来源 IP，IP/IP段，支持ipv4，多个用英文;隔开</p>
     */
    public void setIP(String IP) {
        this.IP = IP;
    }

    public RuleContentRaspAllow() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RuleContentRaspAllow(RuleContentRaspAllow source) {
        if (source.FilterType != null) {
            this.FilterType = new Long(source.FilterType);
        }
        if (source.MatchMode != null) {
            this.MatchMode = new Long(source.MatchMode);
        }
        if (source.Content != null) {
            this.Content = new String(source.Content);
        }
        if (source.AttackType != null) {
            this.AttackType = new String(source.AttackType);
        }
        if (source.IP != null) {
            this.IP = new String(source.IP);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FilterType", this.FilterType);
        this.setParamSimple(map, prefix + "MatchMode", this.MatchMode);
        this.setParamSimple(map, prefix + "Content", this.Content);
        this.setParamSimple(map, prefix + "AttackType", this.AttackType);
        this.setParamSimple(map, prefix + "IP", this.IP);

    }
}

