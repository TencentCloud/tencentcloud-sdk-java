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
package com.tencentcloudapi.wsa.v20250508.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SearchProRequest extends AbstractModel {

    /**
    * <p>搜索词</p>
    */
    @SerializedName("Query")
    @Expose
    private String Query;

    /**
    * <p>返回结果类型，不传默认为0。（<strong>仅旗舰版支持该参数</strong>）</p><p>枚举值：</p><ul><li>0： 公开网页信源结果<pre><code>  注：旗舰版在此模式下会额外返回一部分不影响接口耗时的“优质权威垂直信源”结果。</code></pre></li><li>1： 优质权威垂直信源结果</li><li>2： 混合结果</li></ul>
    */
    @SerializedName("Mode")
    @Expose
    private Long Mode;

    /**
    * <p>指定网址搜索/过滤。</p><ul><li>指定网址搜索：需要查询某个特定网址的内容时，传入&quot;Site=qq.com|sohu.com&quot;，实现只搜索qq.com和sohu.com的结果；每次搜索仅支持指定20个域名。</li><li>指定网址过滤：需要排除某个特定网址的内容时，传入&quot;Site=exclude:qq.com|sohu.com&quot;，实现过滤qq.com和sohu.com的结果；每次搜索最多支持过滤20个域名。</li></ul><p>注意： 该参数与mode参数共同使用时，仅对公开网页信源结果（自然结果）生效，对优质权威垂直信源结果（VR卡）不生效。</p>
    */
    @SerializedName("Site")
    @Expose
    private String Site;

    /**
    * <p>控制返回结果条数，可取值：cnt=10/20/30/40/50。</p><p>枚举值：</p><ul><li>10： 返回10条结果</li><li>20： 返回20条结果</li><li>30： 返回30条结果</li><li>40： 返回40条结果</li><li>50： 返回50条结果</li></ul>
    */
    @SerializedName("Cnt")
    @Expose
    private Long Cnt;

    /**
    * <p>垂直领域搜索。（<strong>仅旗舰版支持该参数</strong>）</p><p>枚举值：</p><ul><li>gov： 政府</li><li>news： 新闻</li><li>acad： 学术</li><li>finance： 财经</li></ul>
    */
    @SerializedName("Industry")
    @Expose
    private String Industry;

    /**
    * <p>大模型友好摘要开关字段</p><p>枚举值：</p><ul><li>open_summary： 【<strong>默认开启</strong>】passage 摘要升级为模型友好摘要，模型根据 query 相关性，从原文中抽取最相关的片段组成摘要，内容均来自原文，更简洁、更相关、更省 token。</li><li>close_summary： passage 摘要关闭模型提炼抽取，回退为原始摘要，可节省约 30ms 耗时。</li></ul>
    */
    @SerializedName("Switch")
    @Expose
    private String Switch;

    /**
    * <p>搜索时效范围，以下五种入参形态不支持混合使用。</p><ul><li><p>d[N]：最近N天，N取值1-30整数，N值为空时默认N=1。</p></li><li><p>m[N]：最近N月，N取值1-12整数，N值为空时默认N=1。</p></li><li><p>y[N]：最近N年，N取值1-5整数，N值为空时默认N=1。</p></li><li><p>yyyy-mm-dd：指定某一日。（不得早于1970-01-01，不得晚于请求当天日期）</p></li><li><p>yyyy-mm-dd,yyyy-mm-dd：从日期A至日期B，包含AB。（日期B不得晚于日期A；二者均不得早于1970-01-01，不得晚于请求当天日期）</p></li></ul><p>示例：2026.6.15分别传参d2/m2/y2进行搜索，则搜索结果的时间范围分别为“2026.6.15、2026.6.14”/“2026.6、2026.5”/“2026、2025”，以此类推。</p><p>枚举值：</p><ul><li>d7： 最近七天</li><li>m3： 最近三月</li><li>y2： 最近两年</li><li>2026-08-20： 2026-08-20当天</li><li>2026-08-20,2026-08-30： 2026-08-20至2026-08-30</li></ul>
    */
    @SerializedName("Freshness")
    @Expose
    private String Freshness;

    /**
    * <p>返回附件子链信息（<strong>仅旗舰版支持该参数</strong>）</p><p>附件子链信息包括&quot;子链标题&quot;和&quot;子链URL&quot;，单个doc最多返回10条子链信息。</p><ul><li>true：返回</li><li>false：不返回</li><li>未传参时默认不返回</li></ul>
    */
    @SerializedName("Deeplinks")
    @Expose
    private Boolean Deeplinks;

    /**
    * <p>是否返回content全文，未传参默认返回截断content</p><p>枚举值：</p><ul><li>true： 返回content全文</li><li>false： 不返回content</li></ul>
    */
    @SerializedName("NeedContent")
    @Expose
    private Boolean NeedContent;

    /**
    * <p>请求版本</p><p>枚举值：</p><ul><li>general： 通用版</li><li>flagship： 旗舰版</li></ul><p>默认值：不传时使用账号在控制台设置的默认版本</p>
    */
    @SerializedName("VersionID")
    @Expose
    private String VersionID;

    /**
    * <p>信源范围控制</p><p>枚举值：</p><ul><li>global_acc： 召回境内+境外低风险站点</li><li>cn_only： 只召回境内站点，过滤全部境外站点</li><li>icp_only： 只召回境内有ICP备案站点</li></ul>
    */
    @SerializedName("SourceScope")
    @Expose
    private String SourceScope;

    /**
     * Get <p>搜索词</p> 
     * @return Query <p>搜索词</p>
     */
    public String getQuery() {
        return this.Query;
    }

    /**
     * Set <p>搜索词</p>
     * @param Query <p>搜索词</p>
     */
    public void setQuery(String Query) {
        this.Query = Query;
    }

    /**
     * Get <p>返回结果类型，不传默认为0。（<strong>仅旗舰版支持该参数</strong>）</p><p>枚举值：</p><ul><li>0： 公开网页信源结果<pre><code>  注：旗舰版在此模式下会额外返回一部分不影响接口耗时的“优质权威垂直信源”结果。</code></pre></li><li>1： 优质权威垂直信源结果</li><li>2： 混合结果</li></ul> 
     * @return Mode <p>返回结果类型，不传默认为0。（<strong>仅旗舰版支持该参数</strong>）</p><p>枚举值：</p><ul><li>0： 公开网页信源结果<pre><code>  注：旗舰版在此模式下会额外返回一部分不影响接口耗时的“优质权威垂直信源”结果。</code></pre></li><li>1： 优质权威垂直信源结果</li><li>2： 混合结果</li></ul>
     */
    public Long getMode() {
        return this.Mode;
    }

    /**
     * Set <p>返回结果类型，不传默认为0。（<strong>仅旗舰版支持该参数</strong>）</p><p>枚举值：</p><ul><li>0： 公开网页信源结果<pre><code>  注：旗舰版在此模式下会额外返回一部分不影响接口耗时的“优质权威垂直信源”结果。</code></pre></li><li>1： 优质权威垂直信源结果</li><li>2： 混合结果</li></ul>
     * @param Mode <p>返回结果类型，不传默认为0。（<strong>仅旗舰版支持该参数</strong>）</p><p>枚举值：</p><ul><li>0： 公开网页信源结果<pre><code>  注：旗舰版在此模式下会额外返回一部分不影响接口耗时的“优质权威垂直信源”结果。</code></pre></li><li>1： 优质权威垂直信源结果</li><li>2： 混合结果</li></ul>
     */
    public void setMode(Long Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>指定网址搜索/过滤。</p><ul><li>指定网址搜索：需要查询某个特定网址的内容时，传入&quot;Site=qq.com|sohu.com&quot;，实现只搜索qq.com和sohu.com的结果；每次搜索仅支持指定20个域名。</li><li>指定网址过滤：需要排除某个特定网址的内容时，传入&quot;Site=exclude:qq.com|sohu.com&quot;，实现过滤qq.com和sohu.com的结果；每次搜索最多支持过滤20个域名。</li></ul><p>注意： 该参数与mode参数共同使用时，仅对公开网页信源结果（自然结果）生效，对优质权威垂直信源结果（VR卡）不生效。</p> 
     * @return Site <p>指定网址搜索/过滤。</p><ul><li>指定网址搜索：需要查询某个特定网址的内容时，传入&quot;Site=qq.com|sohu.com&quot;，实现只搜索qq.com和sohu.com的结果；每次搜索仅支持指定20个域名。</li><li>指定网址过滤：需要排除某个特定网址的内容时，传入&quot;Site=exclude:qq.com|sohu.com&quot;，实现过滤qq.com和sohu.com的结果；每次搜索最多支持过滤20个域名。</li></ul><p>注意： 该参数与mode参数共同使用时，仅对公开网页信源结果（自然结果）生效，对优质权威垂直信源结果（VR卡）不生效。</p>
     */
    public String getSite() {
        return this.Site;
    }

    /**
     * Set <p>指定网址搜索/过滤。</p><ul><li>指定网址搜索：需要查询某个特定网址的内容时，传入&quot;Site=qq.com|sohu.com&quot;，实现只搜索qq.com和sohu.com的结果；每次搜索仅支持指定20个域名。</li><li>指定网址过滤：需要排除某个特定网址的内容时，传入&quot;Site=exclude:qq.com|sohu.com&quot;，实现过滤qq.com和sohu.com的结果；每次搜索最多支持过滤20个域名。</li></ul><p>注意： 该参数与mode参数共同使用时，仅对公开网页信源结果（自然结果）生效，对优质权威垂直信源结果（VR卡）不生效。</p>
     * @param Site <p>指定网址搜索/过滤。</p><ul><li>指定网址搜索：需要查询某个特定网址的内容时，传入&quot;Site=qq.com|sohu.com&quot;，实现只搜索qq.com和sohu.com的结果；每次搜索仅支持指定20个域名。</li><li>指定网址过滤：需要排除某个特定网址的内容时，传入&quot;Site=exclude:qq.com|sohu.com&quot;，实现过滤qq.com和sohu.com的结果；每次搜索最多支持过滤20个域名。</li></ul><p>注意： 该参数与mode参数共同使用时，仅对公开网页信源结果（自然结果）生效，对优质权威垂直信源结果（VR卡）不生效。</p>
     */
    public void setSite(String Site) {
        this.Site = Site;
    }

    /**
     * Get <p>控制返回结果条数，可取值：cnt=10/20/30/40/50。</p><p>枚举值：</p><ul><li>10： 返回10条结果</li><li>20： 返回20条结果</li><li>30： 返回30条结果</li><li>40： 返回40条结果</li><li>50： 返回50条结果</li></ul> 
     * @return Cnt <p>控制返回结果条数，可取值：cnt=10/20/30/40/50。</p><p>枚举值：</p><ul><li>10： 返回10条结果</li><li>20： 返回20条结果</li><li>30： 返回30条结果</li><li>40： 返回40条结果</li><li>50： 返回50条结果</li></ul>
     */
    public Long getCnt() {
        return this.Cnt;
    }

    /**
     * Set <p>控制返回结果条数，可取值：cnt=10/20/30/40/50。</p><p>枚举值：</p><ul><li>10： 返回10条结果</li><li>20： 返回20条结果</li><li>30： 返回30条结果</li><li>40： 返回40条结果</li><li>50： 返回50条结果</li></ul>
     * @param Cnt <p>控制返回结果条数，可取值：cnt=10/20/30/40/50。</p><p>枚举值：</p><ul><li>10： 返回10条结果</li><li>20： 返回20条结果</li><li>30： 返回30条结果</li><li>40： 返回40条结果</li><li>50： 返回50条结果</li></ul>
     */
    public void setCnt(Long Cnt) {
        this.Cnt = Cnt;
    }

    /**
     * Get <p>垂直领域搜索。（<strong>仅旗舰版支持该参数</strong>）</p><p>枚举值：</p><ul><li>gov： 政府</li><li>news： 新闻</li><li>acad： 学术</li><li>finance： 财经</li></ul> 
     * @return Industry <p>垂直领域搜索。（<strong>仅旗舰版支持该参数</strong>）</p><p>枚举值：</p><ul><li>gov： 政府</li><li>news： 新闻</li><li>acad： 学术</li><li>finance： 财经</li></ul>
     */
    public String getIndustry() {
        return this.Industry;
    }

    /**
     * Set <p>垂直领域搜索。（<strong>仅旗舰版支持该参数</strong>）</p><p>枚举值：</p><ul><li>gov： 政府</li><li>news： 新闻</li><li>acad： 学术</li><li>finance： 财经</li></ul>
     * @param Industry <p>垂直领域搜索。（<strong>仅旗舰版支持该参数</strong>）</p><p>枚举值：</p><ul><li>gov： 政府</li><li>news： 新闻</li><li>acad： 学术</li><li>finance： 财经</li></ul>
     */
    public void setIndustry(String Industry) {
        this.Industry = Industry;
    }

    /**
     * Get <p>大模型友好摘要开关字段</p><p>枚举值：</p><ul><li>open_summary： 【<strong>默认开启</strong>】passage 摘要升级为模型友好摘要，模型根据 query 相关性，从原文中抽取最相关的片段组成摘要，内容均来自原文，更简洁、更相关、更省 token。</li><li>close_summary： passage 摘要关闭模型提炼抽取，回退为原始摘要，可节省约 30ms 耗时。</li></ul> 
     * @return Switch <p>大模型友好摘要开关字段</p><p>枚举值：</p><ul><li>open_summary： 【<strong>默认开启</strong>】passage 摘要升级为模型友好摘要，模型根据 query 相关性，从原文中抽取最相关的片段组成摘要，内容均来自原文，更简洁、更相关、更省 token。</li><li>close_summary： passage 摘要关闭模型提炼抽取，回退为原始摘要，可节省约 30ms 耗时。</li></ul>
     */
    public String getSwitch() {
        return this.Switch;
    }

    /**
     * Set <p>大模型友好摘要开关字段</p><p>枚举值：</p><ul><li>open_summary： 【<strong>默认开启</strong>】passage 摘要升级为模型友好摘要，模型根据 query 相关性，从原文中抽取最相关的片段组成摘要，内容均来自原文，更简洁、更相关、更省 token。</li><li>close_summary： passage 摘要关闭模型提炼抽取，回退为原始摘要，可节省约 30ms 耗时。</li></ul>
     * @param Switch <p>大模型友好摘要开关字段</p><p>枚举值：</p><ul><li>open_summary： 【<strong>默认开启</strong>】passage 摘要升级为模型友好摘要，模型根据 query 相关性，从原文中抽取最相关的片段组成摘要，内容均来自原文，更简洁、更相关、更省 token。</li><li>close_summary： passage 摘要关闭模型提炼抽取，回退为原始摘要，可节省约 30ms 耗时。</li></ul>
     */
    public void setSwitch(String Switch) {
        this.Switch = Switch;
    }

    /**
     * Get <p>搜索时效范围，以下五种入参形态不支持混合使用。</p><ul><li><p>d[N]：最近N天，N取值1-30整数，N值为空时默认N=1。</p></li><li><p>m[N]：最近N月，N取值1-12整数，N值为空时默认N=1。</p></li><li><p>y[N]：最近N年，N取值1-5整数，N值为空时默认N=1。</p></li><li><p>yyyy-mm-dd：指定某一日。（不得早于1970-01-01，不得晚于请求当天日期）</p></li><li><p>yyyy-mm-dd,yyyy-mm-dd：从日期A至日期B，包含AB。（日期B不得晚于日期A；二者均不得早于1970-01-01，不得晚于请求当天日期）</p></li></ul><p>示例：2026.6.15分别传参d2/m2/y2进行搜索，则搜索结果的时间范围分别为“2026.6.15、2026.6.14”/“2026.6、2026.5”/“2026、2025”，以此类推。</p><p>枚举值：</p><ul><li>d7： 最近七天</li><li>m3： 最近三月</li><li>y2： 最近两年</li><li>2026-08-20： 2026-08-20当天</li><li>2026-08-20,2026-08-30： 2026-08-20至2026-08-30</li></ul> 
     * @return Freshness <p>搜索时效范围，以下五种入参形态不支持混合使用。</p><ul><li><p>d[N]：最近N天，N取值1-30整数，N值为空时默认N=1。</p></li><li><p>m[N]：最近N月，N取值1-12整数，N值为空时默认N=1。</p></li><li><p>y[N]：最近N年，N取值1-5整数，N值为空时默认N=1。</p></li><li><p>yyyy-mm-dd：指定某一日。（不得早于1970-01-01，不得晚于请求当天日期）</p></li><li><p>yyyy-mm-dd,yyyy-mm-dd：从日期A至日期B，包含AB。（日期B不得晚于日期A；二者均不得早于1970-01-01，不得晚于请求当天日期）</p></li></ul><p>示例：2026.6.15分别传参d2/m2/y2进行搜索，则搜索结果的时间范围分别为“2026.6.15、2026.6.14”/“2026.6、2026.5”/“2026、2025”，以此类推。</p><p>枚举值：</p><ul><li>d7： 最近七天</li><li>m3： 最近三月</li><li>y2： 最近两年</li><li>2026-08-20： 2026-08-20当天</li><li>2026-08-20,2026-08-30： 2026-08-20至2026-08-30</li></ul>
     */
    public String getFreshness() {
        return this.Freshness;
    }

    /**
     * Set <p>搜索时效范围，以下五种入参形态不支持混合使用。</p><ul><li><p>d[N]：最近N天，N取值1-30整数，N值为空时默认N=1。</p></li><li><p>m[N]：最近N月，N取值1-12整数，N值为空时默认N=1。</p></li><li><p>y[N]：最近N年，N取值1-5整数，N值为空时默认N=1。</p></li><li><p>yyyy-mm-dd：指定某一日。（不得早于1970-01-01，不得晚于请求当天日期）</p></li><li><p>yyyy-mm-dd,yyyy-mm-dd：从日期A至日期B，包含AB。（日期B不得晚于日期A；二者均不得早于1970-01-01，不得晚于请求当天日期）</p></li></ul><p>示例：2026.6.15分别传参d2/m2/y2进行搜索，则搜索结果的时间范围分别为“2026.6.15、2026.6.14”/“2026.6、2026.5”/“2026、2025”，以此类推。</p><p>枚举值：</p><ul><li>d7： 最近七天</li><li>m3： 最近三月</li><li>y2： 最近两年</li><li>2026-08-20： 2026-08-20当天</li><li>2026-08-20,2026-08-30： 2026-08-20至2026-08-30</li></ul>
     * @param Freshness <p>搜索时效范围，以下五种入参形态不支持混合使用。</p><ul><li><p>d[N]：最近N天，N取值1-30整数，N值为空时默认N=1。</p></li><li><p>m[N]：最近N月，N取值1-12整数，N值为空时默认N=1。</p></li><li><p>y[N]：最近N年，N取值1-5整数，N值为空时默认N=1。</p></li><li><p>yyyy-mm-dd：指定某一日。（不得早于1970-01-01，不得晚于请求当天日期）</p></li><li><p>yyyy-mm-dd,yyyy-mm-dd：从日期A至日期B，包含AB。（日期B不得晚于日期A；二者均不得早于1970-01-01，不得晚于请求当天日期）</p></li></ul><p>示例：2026.6.15分别传参d2/m2/y2进行搜索，则搜索结果的时间范围分别为“2026.6.15、2026.6.14”/“2026.6、2026.5”/“2026、2025”，以此类推。</p><p>枚举值：</p><ul><li>d7： 最近七天</li><li>m3： 最近三月</li><li>y2： 最近两年</li><li>2026-08-20： 2026-08-20当天</li><li>2026-08-20,2026-08-30： 2026-08-20至2026-08-30</li></ul>
     */
    public void setFreshness(String Freshness) {
        this.Freshness = Freshness;
    }

    /**
     * Get <p>返回附件子链信息（<strong>仅旗舰版支持该参数</strong>）</p><p>附件子链信息包括&quot;子链标题&quot;和&quot;子链URL&quot;，单个doc最多返回10条子链信息。</p><ul><li>true：返回</li><li>false：不返回</li><li>未传参时默认不返回</li></ul> 
     * @return Deeplinks <p>返回附件子链信息（<strong>仅旗舰版支持该参数</strong>）</p><p>附件子链信息包括&quot;子链标题&quot;和&quot;子链URL&quot;，单个doc最多返回10条子链信息。</p><ul><li>true：返回</li><li>false：不返回</li><li>未传参时默认不返回</li></ul>
     */
    public Boolean getDeeplinks() {
        return this.Deeplinks;
    }

    /**
     * Set <p>返回附件子链信息（<strong>仅旗舰版支持该参数</strong>）</p><p>附件子链信息包括&quot;子链标题&quot;和&quot;子链URL&quot;，单个doc最多返回10条子链信息。</p><ul><li>true：返回</li><li>false：不返回</li><li>未传参时默认不返回</li></ul>
     * @param Deeplinks <p>返回附件子链信息（<strong>仅旗舰版支持该参数</strong>）</p><p>附件子链信息包括&quot;子链标题&quot;和&quot;子链URL&quot;，单个doc最多返回10条子链信息。</p><ul><li>true：返回</li><li>false：不返回</li><li>未传参时默认不返回</li></ul>
     */
    public void setDeeplinks(Boolean Deeplinks) {
        this.Deeplinks = Deeplinks;
    }

    /**
     * Get <p>是否返回content全文，未传参默认返回截断content</p><p>枚举值：</p><ul><li>true： 返回content全文</li><li>false： 不返回content</li></ul> 
     * @return NeedContent <p>是否返回content全文，未传参默认返回截断content</p><p>枚举值：</p><ul><li>true： 返回content全文</li><li>false： 不返回content</li></ul>
     */
    public Boolean getNeedContent() {
        return this.NeedContent;
    }

    /**
     * Set <p>是否返回content全文，未传参默认返回截断content</p><p>枚举值：</p><ul><li>true： 返回content全文</li><li>false： 不返回content</li></ul>
     * @param NeedContent <p>是否返回content全文，未传参默认返回截断content</p><p>枚举值：</p><ul><li>true： 返回content全文</li><li>false： 不返回content</li></ul>
     */
    public void setNeedContent(Boolean NeedContent) {
        this.NeedContent = NeedContent;
    }

    /**
     * Get <p>请求版本</p><p>枚举值：</p><ul><li>general： 通用版</li><li>flagship： 旗舰版</li></ul><p>默认值：不传时使用账号在控制台设置的默认版本</p> 
     * @return VersionID <p>请求版本</p><p>枚举值：</p><ul><li>general： 通用版</li><li>flagship： 旗舰版</li></ul><p>默认值：不传时使用账号在控制台设置的默认版本</p>
     */
    public String getVersionID() {
        return this.VersionID;
    }

    /**
     * Set <p>请求版本</p><p>枚举值：</p><ul><li>general： 通用版</li><li>flagship： 旗舰版</li></ul><p>默认值：不传时使用账号在控制台设置的默认版本</p>
     * @param VersionID <p>请求版本</p><p>枚举值：</p><ul><li>general： 通用版</li><li>flagship： 旗舰版</li></ul><p>默认值：不传时使用账号在控制台设置的默认版本</p>
     */
    public void setVersionID(String VersionID) {
        this.VersionID = VersionID;
    }

    /**
     * Get <p>信源范围控制</p><p>枚举值：</p><ul><li>global_acc： 召回境内+境外低风险站点</li><li>cn_only： 只召回境内站点，过滤全部境外站点</li><li>icp_only： 只召回境内有ICP备案站点</li></ul> 
     * @return SourceScope <p>信源范围控制</p><p>枚举值：</p><ul><li>global_acc： 召回境内+境外低风险站点</li><li>cn_only： 只召回境内站点，过滤全部境外站点</li><li>icp_only： 只召回境内有ICP备案站点</li></ul>
     */
    public String getSourceScope() {
        return this.SourceScope;
    }

    /**
     * Set <p>信源范围控制</p><p>枚举值：</p><ul><li>global_acc： 召回境内+境外低风险站点</li><li>cn_only： 只召回境内站点，过滤全部境外站点</li><li>icp_only： 只召回境内有ICP备案站点</li></ul>
     * @param SourceScope <p>信源范围控制</p><p>枚举值：</p><ul><li>global_acc： 召回境内+境外低风险站点</li><li>cn_only： 只召回境内站点，过滤全部境外站点</li><li>icp_only： 只召回境内有ICP备案站点</li></ul>
     */
    public void setSourceScope(String SourceScope) {
        this.SourceScope = SourceScope;
    }

    public SearchProRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SearchProRequest(SearchProRequest source) {
        if (source.Query != null) {
            this.Query = new String(source.Query);
        }
        if (source.Mode != null) {
            this.Mode = new Long(source.Mode);
        }
        if (source.Site != null) {
            this.Site = new String(source.Site);
        }
        if (source.Cnt != null) {
            this.Cnt = new Long(source.Cnt);
        }
        if (source.Industry != null) {
            this.Industry = new String(source.Industry);
        }
        if (source.Switch != null) {
            this.Switch = new String(source.Switch);
        }
        if (source.Freshness != null) {
            this.Freshness = new String(source.Freshness);
        }
        if (source.Deeplinks != null) {
            this.Deeplinks = new Boolean(source.Deeplinks);
        }
        if (source.NeedContent != null) {
            this.NeedContent = new Boolean(source.NeedContent);
        }
        if (source.VersionID != null) {
            this.VersionID = new String(source.VersionID);
        }
        if (source.SourceScope != null) {
            this.SourceScope = new String(source.SourceScope);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Query", this.Query);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamSimple(map, prefix + "Site", this.Site);
        this.setParamSimple(map, prefix + "Cnt", this.Cnt);
        this.setParamSimple(map, prefix + "Industry", this.Industry);
        this.setParamSimple(map, prefix + "Switch", this.Switch);
        this.setParamSimple(map, prefix + "Freshness", this.Freshness);
        this.setParamSimple(map, prefix + "Deeplinks", this.Deeplinks);
        this.setParamSimple(map, prefix + "NeedContent", this.NeedContent);
        this.setParamSimple(map, prefix + "VersionID", this.VersionID);
        this.setParamSimple(map, prefix + "SourceScope", this.SourceScope);

    }
}

