package conf.session.shakers;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.eclipse.collections.api.list.ImmutableList;
import org.eclipse.collections.impl.list.Interval;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

@State(Scope.Thread)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Fork(2)
@Warmup(iterations = 10, time = 2)
@Measurement(iterations = 10, time = 2)
public class EscapeAnalysisLazyBenchmark
{
    private static final int COUNT = 1_000;

    @Param({"1", "500", "1000"})
    int test;

    private final List<Integer> jdkList =
            List.copyOf(Interval.oneTo(COUNT));
    private final ImmutableList<Integer> ecList =
            Interval.oneTo(COUNT).toImmutableList();

    @Benchmark
    public boolean jdkAnyMatch()
    {
        Integer parameter = this.test;
        return jdkList.stream()
                .anyMatch(each -> each.equals(parameter));
    }

    @Benchmark
    public boolean ecLazyAnySatisfy()
    {
        Integer parameter = this.test;
        return ecList.asLazy()
                .anySatisfy(each -> each.equals(parameter));
    }

    @Benchmark
    public boolean jdkAllMatch()
    {
        Integer parameter = this.test;
        return jdkList.stream()
                .allMatch(each -> each < parameter);
    }

    @Benchmark
    public boolean ecLazyAllSatisfy()
    {
        Integer parameter = this.test;
        return ecList.asLazy()
                .allSatisfy(each -> each < parameter);
    }

    @Benchmark
    public boolean jdkNoneMatch()
    {
        Integer parameter = this.test;
        return jdkList.stream()
                .noneMatch(each -> each > parameter);
    }

    @Benchmark
    public boolean ecLazyNoneSatisfy()
    {
        Integer parameter = this.test;
        return ecList.asLazy()
                .noneSatisfy(each -> each > parameter);
    }

    @Benchmark
    public Integer jdkFindFirst()
    {
        Integer parameter = this.test;
        return jdkList.stream()
                .filter(each -> each.equals(parameter))
                .findFirst()
                .orElse(null);
    }

    @Benchmark
    public Integer ecLazyDetect()
    {
        Integer parameter = this.test;
        return ecList.asLazy()
                .detect(each -> each.equals(parameter));
    }

    @Benchmark
    public long jdkCount()
    {
        Integer parameter = this.test;
        return jdkList.stream()
                .filter(each -> each.equals(parameter))
                .count();
    }

    @Benchmark
    public int ecLazyCount()
    {
        Integer parameter = this.test;
        return ecList.asLazy()
                .count(each -> each.equals(parameter));
    }
}
